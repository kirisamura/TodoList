@echo off
setlocal
pushd "%~dp0"
if errorlevel 1 exit /b 1
call refresh_evidence.bat
if errorlevel 1 goto failed
call upload_to_github.bat
if errorlevel 1 goto failed
echo THEME UPDATE SUCCESS: tests, screenshots and GitHub are updated.
popd
exit /b 0
:failed
echo THEME UPDATE FAILED: see the error above.
popd
exit /b 1
