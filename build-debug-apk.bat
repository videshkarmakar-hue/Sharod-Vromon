@echo off
setlocal enabledelayedexpansion
title Clean Debug APK Builder (apktool)

echo ========================================
echo       CLEAN DEBUG APK BUILDER
echo ========================================

set "APKTOOL_DIR=apktool-output"
set "OUT_DIR=build\debug"
set "UNSIGNED=%OUT_DIR%\unsigned.apk"
set "ALIGNED=%OUT_DIR%\aligned.apk"
set "SIGNED=%OUT_DIR%\Sharod-Vromon-debug.apk"

if not exist "%APKTOOL_DIR%\apktool.yml" (
    echo ERROR: %APKTOOL_DIR%\apktool.yml not found.
    pause
    exit /b 1
)

echo.
echo [1/4] Cleaning previous build files...
if exist "%OUT_DIR%" rmdir /s /q "%OUT_DIR%"
mkdir "%OUT_DIR%"

rem apktool caches compiled resources/manifest here; stale cache keeps old versionCode.
if exist "%APKTOOL_DIR%\build" rmdir /s /q "%APKTOOL_DIR%\build"

echo.
echo [2/4] Rebuilding APK from apktool output...
call apktool b "%APKTOOL_DIR%" -o "%UNSIGNED%"
if errorlevel 1 (
    echo.
    echo BUILD FAILED!
    pause
    exit /b 1
)

echo.
echo [3/4] Zipaligning and signing debug APK...
where zipalign >nul 2>nul
if errorlevel 1 (
    echo ERROR: zipalign not found on PATH.
    pause
    exit /b 1
)
where apksigner >nul 2>nul
if errorlevel 1 (
    echo ERROR: apksigner not found on PATH.
    pause
    exit /b 1
)

zipalign -p -f 4 "%UNSIGNED%" "%ALIGNED%"
if errorlevel 1 (
    echo.
    echo ZIPALIGN FAILED!
    pause
    exit /b 1
)

set "DEBUG_KEYSTORE=%USERPROFILE%\.android\debug.keystore"
if not exist "%DEBUG_KEYSTORE%" (
    if not exist "%USERPROFILE%\.android" mkdir "%USERPROFILE%\.android"
    keytool -genkeypair -v -keystore "%DEBUG_KEYSTORE%" -storepass android -alias androiddebugkey -keypass android -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=Android Debug,O=Android,C=US"
)

call apksigner sign --ks "%DEBUG_KEYSTORE%" --ks-pass pass:android --key-pass pass:android --out "%SIGNED%" "%ALIGNED%"
if errorlevel 1 (
    echo.
    echo SIGN FAILED!
    pause
    exit /b 1
)

call apksigner verify --print-certs "%SIGNED%"
del /f /q "%UNSIGNED%" "%ALIGNED%" >nul 2>nul

echo.
echo [4/4] Build completed successfully!

echo.
echo APK LOCATION:
echo %SIGNED%

echo ========================================
echo          BUILD SUCCESSFUL
echo ========================================

pause
