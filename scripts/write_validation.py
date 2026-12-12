"""Summarize completed build, test and screenshot evidence."""
from pathlib import Path
import json


def write_validation(root: Path):
    evidence = root / 'evidence'
    unit = json.loads((evidence / 'unit-tests-summary.json').read_text(encoding='utf-8'))
    ui = (evidence / 'ui-test-results.txt').read_text(encoding='utf-8').strip()
    capture = json.loads((evidence / 'capture-manifest.json').read_text(encoding='utf-8'))
    imported = json.loads((evidence / 'theme-import.json').read_text(encoding='utf-8'))
    assert 'OK (4 tests)' in ui and len(capture['screenshots']) == 11
    assert unit['failures'] == '0' and unit['errors'] == '0'
    text = f'''# Проверка проекта

Собраны APK приложения и инструментальных тестов. Выполнены задачи
`:app:assembleDebug`, `:app:assembleDebugAndroidTest`, `:app:testDebugUnitTest`.

## Тема Material Theme Builder

В Color.kt и Theme.kt подключены {imported['roles_per_scheme']} цветовых ролей светлой
и {imported['roles_per_scheme']} ролей тёмной схемы из предоставленного архива material-theme.zip.
Основной цвет светлой схемы — #565992, тёмной — #C0C1FF.
Используются AppTypography с локальными Inter и AppShapes со скруглениями 8, 16, 24 dp.
Происхождение архива, SHA-256 и значения всех ролей: evidence/theme-import.json.

## Unit-тесты

GameUseCasesTest: tests={unit['tests']}, failures={unit['failures']},
errors={unit['errors']}, skipped={unit['skipped']}, time={unit['time']} s.
Полный результат: evidence/unit-tests.xml.

## Инструментальные тесты

```text
{ui}
```

Полный результат: evidence/ui-test-results.txt. Проверены список из JSON,
чекбокс в обе стороны, переходы List → Detail → List и сохранение счётчика
после пересоздания Activity.

## Реальные снимки экрана

Сохранены 11 PNG в evidence/screenshots: список, прокрутка, подробности,
смена статуса, светлая и тёмная темы, компактный и широкий режимы.
Снимки получены через ADB screencap. Контрольные суммы APK, исходных файлов
темы и снимков находятся в evidence/refresh-manifest.json.
Настройки размера, плотности, поворота и системной темы восстановлены после съёмки.
Используется существующий AVD Android Automotive, поэтому на снимках есть
его системная автомобильная панель.

## Изображения игр и публикация

Оригинальные изображения Minecraft, Hollow Knight и Slay the Spire хранятся
в drawable-nodpi и доступны без интернета. Источники: ARTWORK_SOURCES.md.
Репозиторий проекта: https://github.com/kirisamura/TodoList.
'''
    (root / 'VALIDATION.md').write_text(text, encoding='utf-8')
