# Application Pharmacie - PharmApp

Application Android complète de gestion de pharmacie développée en Kotlin avec Jetpack Compose.

## Fonctionnalités

- ✅ **Gestion des médicaments** : Ajout, modification, suppression et consultation
- ✅ **Recherche** : Recherche par nom, description ou catégorie
- ✅ **Filtrage par catégorie** : Filtrage rapide par type de médicament
- ✅ **Gestion du stock** : Suivi des quantités avec alerte pour stock faible
- ✅ **Base de données locale** : Stockage persistant avec Room Database
- ✅ **Interface moderne** : UI moderne avec Material Design 3

## Architecture

L'application suit l'architecture **MVVM** (Model-View-ViewModel) :

- **Model** : Entités Room (`Medicament`)
- **View** : Écrans Compose (`MedicamentListScreen`, `MedicamentDetailScreen`, etc.)
- **ViewModel** : Logique métier (`MedicamentViewModel`)
- **Repository** : Accès aux données (`MedicamentRepository`)
- **Database** : Room Database (`PharmappDatabase`)

## Structure du projet

```
app/src/main/java/com/example/pharmapp/
├── data/
│   ├── model/          # Modèles de données
│   ├── dao/            # Data Access Objects (Room)
│   ├── database/       # Configuration de la base de données
│   └── repository/     # Repository pattern
├── ui/
│   ├── screens/        # Écrans de l'application
│   ├── components/     # Composants UI réutilisables
│   └── viewmodel/      # ViewModels
├── navigation/         # Navigation Compose
└── MainActivity.kt     # Point d'entrée
```

## Technologies utilisées

- **Kotlin** : Langage de programmation
- **Jetpack Compose** : Framework UI moderne
- **Room Database** : Base de données locale
- **Navigation Compose** : Navigation entre écrans
- **ViewModel** : Gestion de l'état de l'UI
- **Coroutines** : Programmation asynchrone
- **Material Design 3** : Design system

## Installation

1. Clonez le projet
2. Ouvrez-le dans Android Studio
3. Synchronisez les dépendances Gradle
4. Lancez l'application sur un émulateur ou un appareil Android

## Utilisation

### Ajouter un médicament
1. Cliquez sur le bouton **+** en bas à droite
2. Remplissez les informations (nom, prix, quantité, catégorie sont obligatoires)
3. Cliquez sur **Enregistrer**

### Rechercher un médicament
- Utilisez la barre de recherche en haut de l'écran principal
- Les résultats sont filtrés en temps réel

### Filtrer par catégorie
- Utilisez les puces de filtre sous la barre de recherche
- Sélectionnez une catégorie ou "Tous" pour voir tous les médicaments

### Modifier/Supprimer un médicament
- Cliquez sur un médicament pour voir les détails
- Utilisez les boutons d'édition ou de suppression dans la carte du médicament

## Catégories de médicaments

- Antibiotique
- Antalgique
- Vitamine
- Cardiovasculaire
- Digestif
- Dermatologique
- Autre

## Configuration minimale

- **minSdk** : 24 (Android 7.0)
- **targetSdk** : 34 (Android 14)
- **compileSdk** : 34

## Auteur

Application développée avec Kotlin et Jetpack Compose.

