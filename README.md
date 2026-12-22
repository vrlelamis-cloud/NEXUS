# NEXUS — Application Android (Kotlin)

**Deviens autonome. Pour de vrai.**

Version native Android du projet NEXUS.

## Stack
- Kotlin
- Android SDK 34
- Material 3
- ViewBinding
- Fragments + BottomNavigation

## Structure principale

```
app/src/main/java/com/nexus/app/
├── MainActivity.kt
├── data/
│   ├── UserState.kt
│   └── DiagnosticEngine.kt
└── ui/
    ├── WelcomeFragment.kt
    ├── DiagnosticFragment.kt
    ├── DashboardFragment.kt
    ├── HousingFragment.kt
    ├── IncomeFragment.kt
    └── AvatarFragment.kt
```

## Fonctionnalités MVP implémentées
- Écran d’accueil
- Diagnostic complet en 4 étapes
- Calcul des scores (logement, revenus, réseau, capacité d’action)
- 3 leviers prioritaires personnalisés
- Tableau de bord
- Écrans Logement / Revenus / Avatar (données de démonstration)
- Navigation bottom

## Prochaines étapes recommandées
1. Persistance avec DataStore ou Room
2. Upload photo + génération d’avatar (ML Kit ou API)
3. Vraies données de matching et missions
4. Évolution visuelle de l’avatar
5. Tests unitaires + UI
6. Sécurité et proguard
7. Publication Play Store

## Ouvrir le projet
Ouvrir le dossier `nexus-android` dans Android Studio.
Sync Gradle, puis Run sur émulateur ou appareil.
