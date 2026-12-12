@echo off
rem Build and test script (Windows). Called from .github/workflows/ci.yml
setlocal
cd /d "%~dp0"

echo == Configure: tool versions ==
java -version || exit /b 1
call mvn -v || exit /b 1

echo == Build + Test ==
call mvn -B -ntp clean verify || exit /b 1

echo == Run: build\hello.jar ==
java -jar build\hello.jar || exit /b 1

echo CI OK
