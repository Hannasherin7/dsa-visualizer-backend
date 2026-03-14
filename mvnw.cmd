@echo off
setlocal

set "BASE_DIR=%~dp0"
set "MAVEN_HOME=%BASE_DIR%.tools\apache-maven-3.9.14"
set "LOCAL_JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.10.7-hotspot"

if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
  echo Local Maven was not found at "%MAVEN_HOME%".
  exit /b 1
)

if exist "%LOCAL_JAVA_HOME%\bin\java.exe" (
  set "JAVA_HOME=%LOCAL_JAVA_HOME%"
  set "PATH=%JAVA_HOME%\bin;%PATH%"
)

call "%MAVEN_HOME%\bin\mvn.cmd" %*
