@echo off
setlocal
chcp 65001 >nul
pushd "%~dp0"
if errorlevel 1 exit /b 1
set "GB_GIT=C:\Program Files\WindowsApps\OpenAI.CodexPrimaryRuntime.v26-1210-742-0_26.1210.742.0_x64__3k8sg7r9htsxt\dependencies\native\git\cmd\git.exe"
if not exist "%GB_GIT%" (
    echo ERROR: Git executable was not found.
    goto failed
)
if not exist "app\build.gradle.kts" (
    echo ERROR: Run this file from the GameBacklog project folder.
    goto failed
)
"%GB_GIT%" --version
if errorlevel 1 goto failed
if /i "%~1"=="--check" (
    echo CHECK OK: Git executable and project folder are available.
    popd
    exit /b 0
)

if not exist ".git" (
    "%GB_GIT%" init -b main
    if errorlevel 1 goto failed
)
"%GB_GIT%" config user.name "Александров Павел Андреевич"
if errorlevel 1 goto failed
"%GB_GIT%" config user.email "paveleksandrov025@gmail.com"
if errorlevel 1 goto failed
"%GB_GIT%" add .
if errorlevel 1 goto failed
"%GB_GIT%" diff --cached --quiet
if errorlevel 1 (
    "%GB_GIT%" commit -m "Module 3: TodoList"
    if errorlevel 1 goto failed
)
"%GB_GIT%" branch -M main
if errorlevel 1 goto failed
"%GB_GIT%" remote get-url origin >nul 2>nul
if errorlevel 1 (
    "%GB_GIT%" remote add origin https://github.com/kirisamura/TodoList.git
) else (
    "%GB_GIT%" remote set-url origin https://github.com/kirisamura/TodoList.git
)
if errorlevel 1 goto failed
echo Uploading to https://github.com/kirisamura/TodoList ...
"%GB_GIT%" push -u origin main
if errorlevel 1 goto failed
echo UPLOAD SUCCESS: https://github.com/kirisamura/TodoList
popd
exit /b 0

:failed
echo UPLOAD FAILED: copy the error shown above.
popd
exit /b 1
