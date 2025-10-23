@ECHO OFF
setlocal

set MAVEN_WRAPPER_JAR=.mvn\wrapper\maven-wrapper.jar
set MAVEN_WRAPPER_URL=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar

rem Find java
set JAVA_EXE=
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set JAVA_EXE=%JAVA_HOME%\bin\java.exe
if not defined JAVA_EXE for %%i in (java.exe) do set JAVA_EXE=%%~$PATH:i
if not defined JAVA_EXE (
  echo Java not found. Please install Java 17+ and ensure it is on PATH or set JAVA_HOME.
  exit /b 1
)

rem Ensure wrapper jar exists
if not exist .mvn\wrapper mkdir .mvn\wrapper >NUL 2>&1
if not exist "%MAVEN_WRAPPER_JAR%" (
  echo Downloading Maven Wrapper from %MAVEN_WRAPPER_URL%
  powershell -NoProfile -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest -Uri '%MAVEN_WRAPPER_URL%' -OutFile '%MAVEN_WRAPPER_JAR%'" || (
    echo Failed to download Maven Wrapper jar.
    exit /b 1
  )
)

"%JAVA_EXE%" -classpath "%MAVEN_WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
exit /b %ERRORLEVEL%


