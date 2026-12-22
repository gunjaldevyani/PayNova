@echo off
echo Starting PayNova Titlepage...
echo.

cd /d "%~dp0"

echo Cleaning previous build...
call mvn clean

echo Building and running Titlepage...
call mvn clean javafx:run

pause 