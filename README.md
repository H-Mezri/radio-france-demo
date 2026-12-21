# Radio France Demo  
App KMP (Android + iOS): Elle affiche la liste des stations (radios et web radios)  
récupérée sur l'API GraphQL Radio France. La lecture se fait en direct et en arrière-plan  

## Demo

https://github.com/user-attachments/assets/d6d16aac-f532-4401-8cb0-562057230e84

## Clé d'API  
La clé n'est pas versionnée. Ajoutez-la dans `local.properties`, à la racine :  
```
RF_API_KEY=<votre clé>
```  
Vous pouvez aussi la définir dans la variable d'environnement `RF_API_KEY`  
Sans clé, le build échoue avec un message explicite  

## Architecture
Compose Multiplatform, Clean Architecture et MVI  
Le flux des dépendances : data → domain ← ui  
Modules:  
- `androidApp`, `iosApp`: Points d'entrée des plateformes
- `shared` (Dirty module): injection de dépendances (Koin), navigation, `App()`
- `feature:home`: Liste des stations (data / domain / ui)
- `feature:player`: Mini-player (collapsed / expanded)
- `core:designsystem`: Thème et composants UI
- `core:network`: Client Apollo, cache SQLite
- `core:player`: Lecture : Media3 (Android), AVPlayer (iOS)
- `core:domain`, `core:logging`: Couche domaine partagée, logs
- `Tests unitaires`: `GetStationsUseCaseTest` et `HomeViewModelTest` seulement, faute de temps. Ils servent d'exemple
- `konsistTest`: Vérification d'architecture
- `build-logic`: Plugins de convention Gradle

## Revue de code
Le skill Claude Code `.claude/skills/review-changes` sert à relire les changements avant chaque commit (`/review-changes`)  
Il vérifie l'architecture, le design system et l'injection Koin, puis lance les builds Android et iOS
