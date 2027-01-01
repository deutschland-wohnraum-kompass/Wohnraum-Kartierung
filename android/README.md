# Wohnraum-Kompass Android

An open-source Android starter application for **Deutschland Wohnraum-Kompass**.

> Finden. Vergleichen. Entscheiden.

## Current status

This is an early UI foundation built with Kotlin and Jetpack Compose. It includes:
- Home / map-inspired discovery screen
- Search and basic filter controls
- Sample rental-property cards
- Property detail screen
- Favorites screen
- Profile / project activity placeholder

**All properties and prices are fictional demo data.** No live listings are collected or displayed yet.

## Technology

- Kotlin
- Jetpack Compose + Material 3
- Android Gradle Plugin
- Minimum supported Android version: Android 15 (API 35) and newer

## Open in Android Studio

1. Extract this folder.
2. Open the `android` folder in Android Studio.
3. Allow Gradle sync to finish.
4. Run the `app` configuration on an emulator or Android device.

Android Studio may ask to install a compatible Android SDK or update Gradle components.

## Project structure

```text
android/
├── app/
│   └── src/main/
│       ├── java/de/wohnraumkompass/android/
│       │   ├── MainActivity.kt
│       │   └── ui/
│       │       ├── App.kt
│       │       └── theme/
│       └── res/values/
├── build.gradle.kts
└── settings.gradle.kts
```

## Planned next steps

1. Add automated tests and accessibility checks.
2. Replace the map placeholder with an interactive map (MapLibre or another suitable map SDK).
3. Define the backend API contract.
4. Connect to the central database through the backend.
5. Add secure authentication and user-specific favorites.
6. Add permitted listing-source integrations and update notifications.

## Data and security

- Never commit API keys, access tokens, passwords, personal data, or private listing notes.
- The app must communicate with the backend; secrets must not be embedded in the Android client.
- Listing-source integrations must respect each provider's API terms, licenses, and access rules.

## Contributing

See [CONTRIBUTING.md](../CONTRIBUTING.md) in the repository root when this starter is integrated into the main repository.

## License

MIT. See the repository-level `LICENSE` file.
