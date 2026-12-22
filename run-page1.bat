@echo off
echo Running PayNova Page1 JavaFX Application...
echo.

REM Clean and compile
echo Cleaning and compiling...
call mvn clean compile

REM Run the application
echo Starting the application...
call mvn javafx:run

pause 