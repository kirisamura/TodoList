# Проверка проекта

Собраны APK приложения и инструментальных тестов. Выполнены задачи
`:app:assembleDebug`, `:app:assembleDebugAndroidTest`, `:app:testDebugUnitTest`.

## Тема Material Theme Builder

В Color.kt и Theme.kt подключены 35 цветовых ролей светлой
и 35 ролей тёмной схемы из предоставленного архива material-theme.zip.
Основной цвет светлой схемы — #565992, тёмной — #C0C1FF.
Используются AppTypography с локальными Inter и AppShapes со скруглениями 8, 16, 24 dp.
Происхождение архива, SHA-256 и значения всех ролей: evidence/theme-import.json.

## Unit-тесты

GameUseCasesTest: tests=4, failures=0,
errors=0, skipped=0, time=0.12 s.
Полный результат: evidence/unit-tests.xml.

## Инструментальные тесты

```text
com.example.gamebacklog.ConfigurationTest:.

com.example.gamebacklog.GameUiTest:...



Time: 10.005



OK (4 tests)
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
