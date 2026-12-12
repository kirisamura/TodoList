# Игры на прохождение — модуль 3

Автор: Александров Павел Андреевич, ИКБО-68-24.

Учебный Android-проект на Kotlin и Jetpack Compose. Все восемь заданий
собраны в одном приложении. TodoList из заданий 7–8 адаптирован под список
игр: задача — пройти игру, завершение задачи — отметка «Пройдено».

## Запуск

1. Распакуйте архив в папку с коротким путём, например `C:\Android\GameBacklog`.
2. Откройте **папку GameBacklog** через File → Open в Android Studio.
3. В SDK Manager установите Android SDK Platform 35 и Android SDK Build-Tools 35.0.0.
4. В Settings → Build, Execution, Deployment → Build Tools → Gradle выберите
   Gradle JDK 17 или 21. Gradle Distribution — Wrapper.
5. Дождитесь Gradle Sync. При первом запуске нужен интернет к Google Maven,
   Maven Central, Gradle Plugin Portal и services.gradle.org.
6. Создайте эмулятор с Android 7.0/API 24 или новее и нажмите Run.

Не используйте ручную замену Gradle на 9.x: в проекте зафиксированы совместимые
AGP 8.9.2, Gradle 8.11.1 и Kotlin/Compose Compiler 2.1.20.
Файл `local.properties` Android Studio создаёт локально; в архив он не включён.

## Соответствие заданиям

| № | Реализация |
|---|---|
| 1 | GameCardModel, GameCard, LazyColumn в GameListScreen |
| 2 | Color.kt, Type.kt, Shape.kt, Theme.kt; локальные файлы Inter в res/font |
| 3 | 6 методов MainActivity, тег Logcat `GameLifecycle` |
| 4 | Счётчик «Сессии» в GameViewModel, SavedStateHandle, кнопка «+ Сессия» |
| 5 | NavHost: Home → Details/{gameId} → Home, кнопки «Подробнее»/«Назад» |
| 6 | calculateWindowSizeClass; Compact — одна панель, Medium/Expanded — две |
| 7 | Data/Domain/Presentation, JSON, 2 use case, StateFlow, локальная смена статуса |
| 8 | 4 unit-теста и 4 UI-теста (включая пересоздание Activity) |

Пользовательская палитра уже подключена. Экспорт из Material Theme Builder
в этой среде не выполнялся. Для буквального выполнения соответствующего
пункта методички откройте https://material-foundation.github.io/material-theme-builder/,
задайте основной цвет `#5256A9`, экспортируйте тему и перенесите её роли
в `presentation/ui/theme/Color.kt`, сохранив имена `LightColors` и `DarkColors`.
Не заменяйте Inter, AppTypography и AppShapes стандартными при импорте темы.
Сделайте скриншот редактора для отчёта. Цвета после экспорта могут отличаться
от текущей вручную подготовленной палитры.

## Поведение данных

В `app/src/main/assets/games.json` ровно три игры. Изображения — оригинальная графика Minecraft с minecraft.net и обложки Hollow Knight и Slay the Spire со страниц игр в Steam. JPEG сохранены в `res/drawable-nodpi`, поэтому доступны без интернета. Источники и авторы перечислены в `ARTWORK_SOURCES.md`. Ресурс выбирается по imageKey.

Файл JSON используется для начальной загрузки. Изменения статусов хранятся
только в памяти репозитория и не записываются в assets. Они переживают
поворот экрана, но сбрасываются после завершения процесса приложения.
Это соответствует локальной заглушке из методички.
Счётчик хранится во ViewModel и SavedStateHandle.
Системная кнопка «Назад» и экранная кнопка возвращают к списку.
На широком экране список и подробности видны одновременно.

## Тесты

В терминале Android Studio в корне проекта:

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
.\gradlew.bat :app:connectedDebugAndroidTest
```

Для второй команды нужен запущенный эмулятор или разрешённое USB-устройство.
Отчёты Gradle появятся в `app/build/reports/tests/` и
`app/build/reports/androidTests/connected/`.

Проверенные результаты и ограничения приведены в `VALIDATION.md`.
Не заменяйте фактические результаты фразой BUILD SUCCESSFUL до запуска Gradle.

## Скриншоты для отчёта

См. `SCREENSHOTS.md`. Документ Word содержит подписанные места для реальных
снимков экрана. Чужие скриншоты и результаты из работы-примера не использованы.

## Публикация на GitHub

Создайте пустой репозиторий GameBacklog в своём аккаунте GitHub, затем
выполните из корня проекта, подставив свой адрес:

```powershell
git init
git add .
git commit -m "Module 3: Game Backlog app and tests"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/GameBacklog.git
git push -u origin main
```

При необходимости выполните вход в GitHub через окно браузера, открытое Git.
Скопируйте **ссылку на свой репозиторий** в отмеченное поле отчёта.
Публикация в аккаунте пользователя автоматически не выполнялась.
Не загружайте local.properties, .gradle, .idea и каталоги build.

## Обновление приложения и скриншотов

После замены ресурсов запустите в терминале Android Studio `./refresh_evidence.bat`. Скрипт собирает APK и unit-тесты в offline-режиме, устанавливает APK приложения и тестов, выполняет AndroidJUnitRunner и сохраняет 11 новых снимков экрана. На компьютере должен быть запущен один эмулятор; во время работы скрипта не взаимодействуйте с ним. Итоговая строка: `REFRESH SUCCESS: 4 UI tests and 11 real screenshots`.
