@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -encoding UTF-8 -d out RoundTrip.java || exit /b 1
java -cp out RoundTrip generate || exit /b 1
javac -encoding UTF-8 -d out src\*.java Main.java || exit /b 1
java -cp out Main || exit /b 1
java -cp out RoundTrip reverse || exit /b 1
pause
