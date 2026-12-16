
@echo off
cd /d "%~dp0"

echo Compiling Student Placement Project...

if not exist out mkdir out

javac -cp "lib/*" -d out src/*.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Starting Student Placement Eligibility Checker...
echo.

java -cp "out;lib/*" Main

pause
