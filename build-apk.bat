@echo off
echo ========================================
echo   Compilation de l'APK - Application Pharmacie
echo ========================================
echo.

echo [1/3] Nettoyage du projet...
call gradlew.bat clean
if %errorlevel% neq 0 (
    echo ERREUR: Echec du nettoyage
    pause
    exit /b 1
)

echo.
echo [2/3] Compilation de l'APK Debug...
call gradlew.bat assembleDebug
if %errorlevel% neq 0 (
    echo ERREUR: Echec de la compilation
    pause
    exit /b 1
)

echo.
echo [3/3] Localisation de l'APK...
if exist "app\build\outputs\apk\debug\app-debug.apk" (
    echo.
    echo ========================================
    echo   APK cree avec succes!
    echo ========================================
    echo.
    echo Fichier APK: app\build\outputs\apk\debug\app-debug.apk
    echo.
    echo Pour installer sur votre telephone:
    echo   1. Transferez le fichier APK sur votre telephone
    echo   2. Activez "Sources inconnues" dans les parametres
    echo   3. Ouvrez le fichier APK et installez
    echo.
    explorer app\build\outputs\apk\debug
) else (
    echo ERREUR: APK non trouve
    pause
    exit /b 1
)

pause

