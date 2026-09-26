@echo off

setlocal

if not defined APP_HOME set "APP_HOME=%~dp0"
if "%APP_HOME:~-1%"=="\" set "APP_HOME=%APP_HOME:~0,-1%"

if not defined JAVA_HOME (
	echo The required JAVA_HOME environment variable is not defined >&2
	exit /b 1
)

"%JAVA_HOME%\bin\java.exe" -jar "%APP_HOME%\@project.build.finalName@.jar" %*
