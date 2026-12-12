"""Install the current APKs, run instrumented tests and capture real screens."""
from datetime import datetime, timezone
from pathlib import Path
import hashlib
import json
import os
import subprocess
import sys
import xml.etree.ElementTree as ET
from write_validation import write_validation

ROOT = Path(__file__).resolve().parents[1]
OUT = ROOT / 'evidence'
ADB = Path(os.environ['LOCALAPPDATA']) / 'Android/Sdk/platform-tools/adb.exe'


def run(args, timeout=180, stream=False):
    if stream:
        subprocess.run([str(x) for x in args], cwd=ROOT, timeout=timeout, check=True)
        return ''
    p = subprocess.run([str(x) for x in args], cwd=ROOT, stdout=subprocess.PIPE,
                       stderr=subprocess.STDOUT, timeout=timeout)
    text = p.stdout.decode('utf-8', 'replace')
    print(text, end='' if text.endswith('\n') else '\n', flush=True)
    if p.returncode:
        raise RuntimeError('Command failed with exit code ' + str(p.returncode))
    return text


def main():
    OUT.mkdir(exist_ok=True)
    devices = run([ADB, 'devices'])
    serials = [row.split()[0] for row in devices.splitlines()
               if len(row.split()) == 2 and row.split()[1] == 'device'
               and row.split()[0].startswith('emulator-')]
    if len(serials) != 1:
        raise RuntimeError('Start exactly one emulator before running this script.')
    adb = [ADB, '-s', serials[0]]
    apks = [ROOT / 'app/build/outputs/apk/debug/app-debug.apk',
            ROOT / 'app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk']
    for apk in apks:
        if not apk.is_file():
            raise RuntimeError('Build the APK first: ' + str(apk))
        installed = run(adb + ['install', '-r', '-t', apk])
        if 'Success' not in installed:
            raise RuntimeError('APK installation was not confirmed.')
    tests = run(adb + ['shell', 'am', 'instrument', '-w',
                      'com.example.gamebacklog.test/androidx.test.runner.AndroidJUnitRunner'])
    (ROOT / 'ui-test-results.txt').write_text(tests, encoding='utf-8')
    if 'OK (4 tests)' not in tests:
        raise RuntimeError('Instrumented tests did not pass; see ui-test-results.txt.')
    (OUT / 'ui-test-results.txt').write_text(tests, encoding='utf-8')
    unit_path = ROOT / 'app/build/test-results/testDebugUnitTest/TEST-com.example.gamebacklog.GameUseCasesTest.xml'
    unit_tree = ET.parse(unit_path)
    unit = unit_tree.getroot()
    if (unit.get('tests'), unit.get('failures'), unit.get('errors')) != ('4', '0', '0'):
        raise RuntimeError('Unit tests did not pass.')
    unit.attrib.pop('hostname', None)
    unit_tree.write(OUT / 'unit-tests.xml', encoding='utf-8', xml_declaration=True)
    summary = {k: unit.get(k) for k in ['name', 'tests', 'failures', 'errors', 'skipped', 'timestamp', 'time']}
    summary['testcases'] = [n.get('name') for n in unit.findall('testcase')]
    (OUT / 'unit-tests-summary.json').write_text(json.dumps(summary, indent=2), encoding='utf-8')
    run([sys.executable, ROOT / 'scripts/capture_evidence.py'], timeout=600, stream=True)
    tracked = apks + sorted((ROOT / 'app/src/main/res/drawable-nodpi').glob('game_*.jpg'))
    tracked += sorted((ROOT / 'app/src/main/java/com/example/gamebacklog/presentation/ui/theme').glob('*.kt'))
    tracked += [OUT / 'theme-import.json', OUT / 'unit-tests.xml', OUT / 'ui-test-results.txt']
    tracked += sorted((OUT / 'screenshots').glob('*.png'))
    manifest = {
        'completed_at_utc': datetime.now(timezone.utc).isoformat(),
        'device': serials[0],
        'instrumentation_passed': True,
        'files': {p.relative_to(ROOT).as_posix(): hashlib.sha256(p.read_bytes()).hexdigest()
                  for p in tracked},
    }
    (OUT / 'refresh-manifest.json').write_text(json.dumps(manifest, indent=2), encoding='utf-8')
    write_validation(ROOT)
    print('REFRESH SUCCESS: 4 UI tests and 11 real screenshots', flush=True)


if __name__ == '__main__':
    try:
        main()
    except Exception as error:
        print('REFRESH FAILED: ' + str(error), flush=True)
        raise SystemExit(1)
