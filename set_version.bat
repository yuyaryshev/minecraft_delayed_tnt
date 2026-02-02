@echo off
setlocal

if "%~1"=="" (
  echo Usage: set_version.bat 1.20.1
  exit /b 1
)

set TARGET=versions\gradle.%~1.properties
if not exist "%TARGET%" (
  echo Version file not found: %TARGET%
  exit /b 1
)

copy /Y "%TARGET%" gradle.properties >nul
echo Applied %TARGET% -> gradle.properties
endlocal
