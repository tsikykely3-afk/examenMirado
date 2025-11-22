# 📱 Instructions pour créer l'APK exécutable

## Méthode 1 : Script automatique (RECOMMANDÉ) ⚡

### Pour créer un APK Debug (test) :
1. Double-cliquez sur **`build-apk.bat`**
2. Attendez la fin de la compilation (2-5 minutes)
3. L'APK sera dans : `app\build\outputs\apk\debug\app-debug.apk`

### Pour créer un APK Release (production) :
1. Double-cliquez sur **`build-apk-release.bat`**
2. Attendez la fin de la compilation
3. L'APK sera dans : `app\build\outputs\apk\release\app-release-unsigned.apk`

---

## Méthode 2 : Commandes manuelles

### Ouvrir un terminal dans le dossier du projet :

```bash
# APK Debug (pour tester)
.\gradlew.bat assembleDebug

# APK Release (pour production)
.\gradlew.bat assembleRelease
```

### Localisation des APK générés :

- **Debug** : `app\build\outputs\apk\debug\app-debug.apk`
- **Release** : `app\build\outputs\apk\release\app-release-unsigned.apk`

---

## Méthode 3 : Via Android Studio

1. Ouvrez le projet dans **Android Studio**
2. Menu **Build → Build Bundle(s) / APK(s) → Build APK(s)**
3. Choisissez **Debug** ou **Release**
4. Attendez la compilation
5. Cliquez sur **locate** dans la notification pour ouvrir le dossier

---

## 📲 Installer l'APK sur votre téléphone

### Option A : Via USB (ADB)
```bash
# Connectez votre téléphone via USB
adb install app\build\outputs\apk\debug\app-debug.apk
```

### Option B : Transfert manuel
1. Copiez `app-debug.apk` sur votre téléphone
2. Sur votre téléphone : **Paramètres → Sécurité → Autoriser les sources inconnues**
3. Ouvrez le fichier APK et installez

### Option C : Via Google Drive / Email
1. Uploadez l'APK sur Google Drive
2. Téléchargez-le sur votre téléphone
3. Installez-le

---

## ⚠️ Notes importantes

- **APK Debug** : Plus gros, contient des informations de débogage, facile à installer
- **APK Release** : Plus petit, optimisé, mais nécessite une signature pour distribution
- **Première compilation** : Peut prendre 5-10 minutes (téléchargement des dépendances)
- **Compilations suivantes** : 30 secondes - 2 minutes

---

## 🔧 Résolution de problèmes

### Erreur : "SDK not found"
- Installez Android SDK via Android Studio
- **Tools → SDK Manager → SDK Platforms → Android 14.0 (API 34)**

### Erreur : "Gradle sync failed"
- Vérifiez votre connexion Internet (téléchargement des dépendances)
- **File → Invalidate Caches / Restart** dans Android Studio

### L'APK ne s'installe pas
- Vérifiez que "Sources inconnues" est activé
- Vérifiez que l'APK n'est pas corrompu (taille > 0)
- Essayez de désinstaller une version précédente d'abord

---

## ✅ Vérification rapide

Après compilation, vérifiez que l'APK existe :
```bash
dir app\build\outputs\apk\debug\app-debug.apk
```

La taille devrait être d'environ **5-15 MB**.

---

**Bon développement ! 🚀**

