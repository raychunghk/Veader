# Veader Android Modernization Project

## Overview

Veader is an Android e-book reader application that has been modernized from a legacy codebase targeting early Android (minSdk 3) to a modern Android application using Kotlin, Jetpack Compose, and Clean Architecture.

This project is part of the 2025 modernization plan to bring the application up to current Android development standards.

## Project Structure

```
app/
├── src/main/
│   ├── kotlin/com/ray/veader/
│   │   ├── presentation/           # UI Layer
│   │   │   ├── MainActivity.kt
│   │   │   ├── components/
│   │   │   ├── navigation/
│   │   │   ├── screens/
│   │   │   │   ├── library/
│   │   │   │   ├── reader/
│   │   │   │   ├── browser/
│   │   │   │   └── settings/
│   │   │   └── theme/
│   │   ├── domain/                 # Domain Layer
│   │   │   ├── models/
│   │   │   ├── repositories/
│   │   │   └── usecases/
│   │   ├── data/                   # Data Layer
│   │   │   ├── local/
│   │   │   │   ├── database/
│   │   │   │   │   ├── entities/
│   │   │   │   │   ├── dao/
│   │   │   │   │   └── AppDatabase.kt
│   │   │   │   └── datastore/
│   │   │   ├── repository/
│   │   │   └── sources/
│   │   ├── di/                     # Dependency Injection
│   │   ├── utils/
│   │   └── App.kt
│   ├── res/
│   │   ├── values/
│   │   ├── values-night/
│   │   ├── xml/
│   │   └── proto/
│   └── AndroidManifest.xml
├── src/test/                       # Unit Tests
├── src/androidTest/                # UI Tests
└── build.gradle.kts
```

## Architecture

This project follows Clean Architecture principles with three main layers:

### 1. Presentation Layer (`presentation/`)
- **Jetpack Compose** for UI
- **Material Design 3** theming
- **Navigation Compose** for navigation
- Activities, ViewModels, and UI state management

### 2. Domain Layer (`domain/`)
- **Models**: Business objects (Book, Bookmark, Catalog, ReaderSettings)
- **Repository Interfaces**: Contracts for data access
- **Use Cases**: Business logic encapsulation

### 3. Data Layer (`data/`)
- **Room Database**: Local persistence
- **DataStore**: User preferences
- **Repository Implementations**: Concrete data access

## Tech Stack

| Category | Technology |
|----------|------------|
| Language | Kotlin 2.0 |
| UI | Jetpack Compose with Material 3 |
| Architecture | Clean Architecture + MVVM |
| DI | Hilt |
| Database | Room 2.6 |
| Preferences | DataStore + Protobuf |
| Concurrency | Coroutines + Flow |
| Testing | JUnit, Mockk, Kotest, Turbine |
| Linting | Detekt |
| Logging | Timber |

## Build Configuration

### Version Catalog
All dependencies are managed via `gradle/libs.versions.toml` for consistent versioning.

### Key Gradle Plugins
- `com.android.application`
- `org.jetbrains.kotlin.android`
- `org.jetbrains.kotlin.plugin.compose`
- `com.google.dagger.hilt.android`
- `com.google.devtools.ksp`
- `com.google.protobuf`

## Getting Started

### Prerequisites
- JDK 17+
- Android SDK 35
- Gradle 8.7+

### Building
```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test

# Run lint
./gradlew detekt

# Build with all checks
./gradlew build
```

## Development Workflow

### Adding a New Feature

1. **Create Domain Models** in `domain/models/`
2. **Define Repository Interface** in `domain/repositories/`
3. **Implement Data Layer** in `data/local/database/` or `data/remote/`
4. **Create Use Cases** in `domain/usecases/`
5. **Implement UI** in `presentation/screens/`
6. **Add Hilt Module** in `di/` if needed
7. **Write Tests** in `src/test/`

### Dependency Injection

Hilt modules are organized by concern:

- `AppModule.kt`: Application-level dependencies
- `DatabaseModule.kt`: Room database and DAOs
- `DataStoreModule.kt`: DataStore preferences
- `RepositoryModule.kt`: Repository bindings
- `UseCaseModule.kt`: Use case instances

## Testing

### Unit Tests
Located in `src/test/kotlin/`:

```bash
# Run unit tests
./gradlew testDebugUnitTest

# Run with coverage
./gradlew testDebugUnitTestCoverage
```

### UI Tests
Located in `src/androidTest/kotlin/`:

```bash
# Run instrumented tests
./gradlew connectedAndroidTest
```

## Logging

Timber is configured for logging:

```kotlin
Timber.d("Debug message")
Timber.i("Info message")
Timber.e(exception, "Error message")
```

In debug builds, logs appear in Logcat. In release builds, logs can be configured to send to Firebase Crashlytics.

## Database Schema

Room database version 1 includes:

- **books**: Store book metadata
- **bookmarks**: User reading positions and notes
- **catalogs**: Book collections/categories

Schema is exported to `app/schemas/` for migration tracking.

## DataStore Preferences

Reader preferences are stored using Protocol Buffers:

- Font size, family, colors
- Brightness level
- Dark mode toggle
- Locale setting
- Orientation preference

## Future Enhancements

This Sprint 1 implementation provides the foundational architecture. Future sprints will implement:

- EPUB/PDF parsing and rendering
- Advanced bookmark management
- Cloud sync capabilities
- Search and filter functionality
- Reader gesture controls
- Import/export functionality

## Contributing

1. Follow Clean Architecture principles
2. Write tests for new features
3. Run detekt before committing
4. Update documentation as needed

## References

- [MODERNIZATION_PLAN_2025.md](./docs/MODERNIZATION_PLAN_2025.md)
- [Android Developer Documentation](https://developer.android.com)
- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Hilt Documentation](https://developer.android.com/training/dependency-injection/hilt-android)
- [Room Documentation](https://developer.android.com/topic/libraries/architecture/room)
