---
name: review-changes
description: Revue de code des changements du projet RadioFranceDemo (KMP). Cherche bugs, oublis, fautes d'architecture et écarts de style. À utiliser avant chaque commit, ou sur un commit donné.
argument-hint: "[commit] (par défaut : changements non commités)"
---

# Revue des changements

## Règle absolue
Lecture seule. Ne jamais modifier, créer ou supprimer un fichier. Ne jamais commiter.

## Périmètre
- Sans argument : `git status` + `git diff HEAD` (fichiers indexés, non indexés, non suivis).
- Avec un commit : `git show <commit>`.

## Étapes
1. Lister les fichiers concernés.
2. Lire chaque fichier modifié **en entier**, pas seulement le diff.
3. Lire aussi ce qui dépend du changement (appelants, modules Koin, build.gradle.kts).
4. Appliquer la checklist ci-dessous.
5. Compiler :
   - `./gradlew :androidApp:assembleDebug`
   - `./gradlew compileKotlinIosSimulatorArm64`
   - `./gradlew compileIosMainKotlinMetadata`
6. Produire le rapport.

## Checklist
### Injection (Koin)
- Chaque paramètre de constructeur d'une classe injectée est déclaré dans un module Koin.
- Chaque nouveau module Koin est inclus dans `appModules` (shared).

### Visibilité
- Les implémentations sont `internal` ; seul le contrat est public.
- Aucun élément public n'expose un type `internal`.

### Modules et dépendances
- Aucune feature ne dépend d'une autre feature.
- Dépendances explicites : chaque module déclare lui-même ce qu'il utilise (`implementation`) ; `api` réservé à l'outil qu'un module expose volontairement.
- Le design system ne connaît aucune notion métier (pas d'id de station, pas de callback métier).

### Clean Architecture / MVI
- data → domain ← ui ; l'UI ne voit jamais un type du domain.
- Un `StateMapper` par écran ; état UI immuable ; une seule entrée `onIntent`.
- Aucune valeur en dur qui devrait venir des données (ex. `isPlaying = false` fixe).

### Design system
- Aucune couleur en dur dans les features : passer par `RFTheme.colors`.
- Tous les textes dans les `composeResources/values/strings.xml`.
- Modifiers : ordre cohérent (clip / clickable / border), aucun modifier inutile.

### Plateformes
- Code `androidMain` et `iosMain` compilé tous les deux.
- Ressources libérées (player, observers KVO, collecte de flows).

### Sécurité
- Aucune clé d'API, identifiant d'équipe Apple ou donnée personnelle dans les fichiers commités.

## Rapport
Classé par gravité, une ligne par point, avec `fichier:ligne` :
- 🐛 Bug
- ⚠️ Oubli
- 🏗️ Architecture
- ✨ Style

Terminer par le résultat des 3 builds. Aucune correction appliquée : proposer seulement.
