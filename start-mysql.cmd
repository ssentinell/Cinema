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
if not defined DB_USER set "DB_USER=root"
echo MySQL localhost:3307 - user %DB_USER% - database stp_cinema
powershell.exe -NoProfile -Command "if (-not $env:DB_PASSWORD) { $s = Read-Host 'MySQL password' -AsSecureString; $env:DB_PASSWORD = [System.Net.NetworkCredential]::new('', $s).Password }; & $env:JAVA_EXE -jar 'dist\cinema-1.0.jar' --app.examples=true; exit $LASTEXITCODE"
pause
