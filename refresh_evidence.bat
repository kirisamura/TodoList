@echo off
setlocal
pushd "%~dp0"
call gradlew.bat --offline :app:assembleDebug :app:assembleDebugAndroidTest :app:testDebugUnitTest
if errorlevel 1 goto failed
"C:\Program Files\WindowsApps\OpenAI.CodexPrimaryRuntime.v26-1210-742-0_26.1210.742.0_x64__3k8sg7r9htsxt\dependencies\python\python.exe" "%~dp0scripts\refresh_evidence.py"
if errorlevel 1 goto failed
popd
exit /b 0
:failed
echo REFRESH FAILED: see the error above.
popd
exit /b 1
