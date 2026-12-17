@echo off
setlocal
cd /d "%~dp0"
set "JAVA_EXE=java.exe"
if exist "%USERPROFILE%\.jdks\ms-21.0.10\bin\java.exe" set "JAVA_EXE=%USERPROFILE%\.jdks\ms-21.0.10\bin\java.exe"
if not exist "dist\cinema-1.0.jar" (
    echo Extract the entire archive before starting the application.
    pause
    exit /b 1
)
echo After "Started CinemaApplication" open http://127.0.0.1:8083/
echo Login: admin   Password: student   Stop: Ctrl+C
"%JAVA_EXE%" -jar "dist\cinema-1.0.jar" --spring.profiles.active=demo
pause
