# Accessible Learning Platform for Visually Impaired Students

An inclusive, AI-powered Android learning platform designed specifically for blind and visually impaired individuals. The platform uses native voice interaction and personalized learning paths to make education accessible, engaging, and career-oriented.

## Features

### Core Features (Implemented)
- ✅ User Registration & Authentication
- ✅ MVVM Architecture with Hilt Dependency Injection
- ✅ Room Database for local data storage
- ✅ Navigation system with Jetpack Compose
- ✅ Dashboard with user statistics
- ✅ Basic UI screens for all major features

### Features (In Progress)
- 🔄 Psychometric Test Module (Voice-based assessment)
- 🔄 Domain Selection with AI recommendations
- 🔄 Personalized Roadmap Generation
- 🔄 Learning Content Module with Audio Playback
- 🔄 Daily Quiz System
- 🔄 AI Companion with Voice Features
- 🔄 Leaderboard & Gamification
- 🔄 Accessibility Features (TalkBack, Haptics, Voice Commands)

## Architecture

The app follows **MVVM (Model-View-ViewModel)** architecture pattern:

```
app/
├── data/
│   ├── model/          # Data models (User, Domain, Roadmap, etc.)
│   ├── local/          # Room database, DAOs, Converters
│   └── repository/     # Repository layer for data management
├── di/                 # Hilt dependency injection modules
├── ui/
│   ├── screen/         # Compose UI screens
│   ├── viewmodel/      # ViewModels for state management
│   └── theme/          # Material Design theme
└── util/               # Utility classes (Navigation, Preferences, Accessibility)
```

## Technology Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose
- **Architecture**: MVVM
- **Dependency Injection**: Hilt
- **Database**: Room
- **Navigation**: Navigation Compose
- **State Management**: StateFlow, ViewModel
- **Data Persistence**: DataStore Preferences

## Setup Instructions

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Build and run on an Android device or emulator (API 26+)

## Minimum Requirements

- **Min SDK**: 26 (Android 8.0)
- **Target SDK**: 36 (Android 14)
- **Compile SDK**: 36

## Dependencies

Key dependencies include:
- Jetpack Compose
- Hilt for Dependency Injection
- Room for local database
- Navigation Compose
- DataStore for preferences
- Material 3

## Project Status

This is an active development project. The foundation and core architecture are in place. Features are being implemented incrementally according to the PRD.

## Contributing

This project is designed for accessibility. All contributions should maintain accessibility standards and be tested with screen readers.

## License

[Add your license here]

## Contact

[Add contact information here]

