@echo off
cd /d "%~dp0"
if not exist config.properties (echo Copy config.example.properties to config.properties and set MySQL credentials.& exit /b 1)
if exist dist\KnowVault.jar (
  java -jar dist\KnowVault.jar
  exit /b
)
where mvn >nul 2>nul
if %errorlevel%==0 (mvn -q exec:java) else (call mvnw.cmd -q exec:java)
