@echo off
echo ============================================
echo  iCampus - Recompile All Java Sources
echo ============================================
echo.

set JAVA_HOME=C:\Program Files\Java\jdk-23
set TOMCAT_LIB=C:\Users\mohdf\apache-tomcat-10.1.52-windows-x64\apache-tomcat-10.1.52\lib
set MYSQL_JAR=C:\Users\mohdf\OneDrive\Desktop\mysql-connector-j-9.6.0.jar
set SRC_DIR=src\main\java
set OUT_DIR=src\main\webapp\WEB-INF\classes
set BUILD_DIR=build\classes
set ARTIFACT_DIR=out\artifacts\iCampus_final_war_exploded\WEB-INF\classes

echo [1/3] Compiling Java sources...
"%JAVA_HOME%\bin\javac" -cp "%TOMCAT_LIB%\servlet-api.jar;%MYSQL_JAR%" -d "%OUT_DIR%" -sourcepath "%SRC_DIR%" "%SRC_DIR%\com\college\util\*.java" "%SRC_DIR%\com\college\model\*.java" "%SRC_DIR%\com\college\dao\*.java" "%SRC_DIR%\com\college\servlet\*.java"

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Compilation failed! Fix the errors above and try again.
    pause
    exit /b 1
)

echo [2/3] Copying to build\classes...
xcopy /S /Y /Q "%OUT_DIR%\com" "%BUILD_DIR%\com\" >nul

echo [3/3] Copying to deployment artifact...
if exist "%ARTIFACT_DIR%" (
    xcopy /S /Y /Q "%OUT_DIR%\com" "%ARTIFACT_DIR%\com\" >nul
    echo Deployed to artifact directory.
) else (
    echo Artifact directory not found, skipping.
)

echo.
echo ============================================
echo  Compilation successful!
echo  IMPORTANT: Restart Tomcat in IntelliJ to
echo  pick up the new class files.
echo ============================================
pause
