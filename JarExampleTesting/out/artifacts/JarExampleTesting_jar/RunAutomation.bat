@echo off
title Automation Test Runner
echo ---------------------------------------------------
echo Starting Automation...
echo ---------------------------------------------------

:: Run the JAR file
java -jar JarExampleTesting.jar

:: If there is an error, this keeps the window open
if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Automation failed or encountered an issue.
    pause
) else (
    echo.
    echo Automation finished successfully.
    pause
)