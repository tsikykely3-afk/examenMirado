@echo off
echo ========================================
echo   Compilation de l'APK RELEASE - Application Pharmacie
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
echo [2/3] Compilation de l'APK Release...
call gradlew.bat assembleRelease
if %errorlevel% neq 0 (
    echo ERREUR: Echec de la compilation
    pause
    exit /b 1
)

echo.
echo [3/3] Localisation de l'APK...
if exist "app\build\outputs\apk\release\app-release-unsigned.apk" (
    echo.
    echo ========================================
    echo   APK RELEASE cree avec succes!
    echo ========================================
    echo.
    echo Fichier APK: app\build\outputs\apk\release\app-release-unsigned.apk
    echo.
    echo NOTE: Cet APK n'est pas signe. Pour la distribution:
    echo   - Signez l'APK avec votre cle de signature
    echo   - Ou utilisez l'APK debug pour les tests
    echo.
    explorer app\build\outputs\apk\release
) else (
    echo ERREUR: APK non trouve
    pause
    exit /b 1
)

pause

