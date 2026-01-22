# Architecture Documentation

This document provides a quick reference for the architectural structure and patterns used in the Veader Android project.

## Clean Architecture Layers

```
┌─────────────────────────────────────────────────┐
│                Presentation Layer                │
│    (Activities, Composables, ViewModels)        │
└─────────────────────┬───────────────────────────┘
                      │ depends on
                      ▼
┌─────────────────────────────────────────────────┐
│                  Domain Layer                    │
│   (Use Cases, Repository Interfaces, Models)    │
└─────────────────────┬───────────────────────────┘
                      │ implements/uses
                      ▼
┌─────────────────────────────────────────────────┐
│                   Data Layer                     │
│  (Repositories, Database, DataStore, APIs)      │
└─────────────────────────────────────────────────┘
```

## Layer Responsibilities

### Presentation Layer
- **UI Components**: Jetpack Compose screens and components
- **State Management**: UI states, ViewModels
- **Navigation**: Navigation graph setup
- **Theme**: Material Design 3 theming

### Domain Layer
- **Business Logic**: Use cases encapsulating business rules
- **Models**: Domain entities (Book, Bookmark, Catalog, ReaderSettings)
- **Interfaces**: Repository contracts defining data access

### Data Layer
- **Repositories**: Implementations of repository interfaces
- **Database**: Room entities, DAOs, database configuration
- **DataStore**: User preferences management
- **Data Sources**: Local/remote data sources

## Key Design Patterns

### Dependency Injection (Hilt)
All dependencies are provided through Hilt modules:

```kotlin
@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(): AppDatabase { ... }
}
```

### Repository Pattern
Abstraction over data sources:

```kotlin
interface BookRepository {
    fun getAllBooks(): Flow<List<Book>>
    suspend fun getBookById(id: String): Book?
    // ...
}
```

### Use Case Pattern
Encapsulates business logic:

```kotlin
class SearchBooksUseCase(
    private val bookRepository: BookRepository
) {
    operator fun invoke(query: String): Flow<List<Book>> {
        return bookRepository.searchBooks(query)
    }
}
```

### Flow/Coroutines
Asynchronous data streaming:

```kotlin
// In repository
fun getAllBooks(): Flow<List<Book>> = db.flow { ... }

// In ViewModel
val books: StateFlow<List<Book>> = searchBooksUseCase(query).stateIn(...)
```

## Project Structure Guide

### Adding a New Feature

1. **Domain Layer**
   - Create model in `domain/models/`
   - Define repository interface in `domain/repositories/`
   - Create use cases in `domain/usecases/`

2. **Data Layer**
   - Create entity in `data/local/database/entities/`
   - Create DAO in `data/local/database/dao/`
   - Implement repository in `data/repository/`

3. **DI Layer**
   - Add bindings in `di/RepositoryModule.kt`
   - Add use case providers in `di/UseCaseModule.kt`

4. **Presentation Layer**
   - Create screen in `presentation/screens/<feature>/`
   - Add navigation route in `presentation/navigation/`
   - Update theme if needed in `presentation/theme/`

### Adding a New Screen

1. Create Composable in `presentation/screens/<feature>/`
2. Add navigation route in `NavGraph.kt`
3. Add bottom nav item if needed
4. Configure theme integration

### Modifying Database

1. Update entities in `data/local/database/entities/`
2. Add/Modify DAOs in `data/local/database/dao/`
3. Update `AppDatabase.kt`
4. Configure migration in `DatabaseModule.kt`

### Adding Preferences

1. Update `reader_preferences.proto`
2. Add accessor methods in `ReaderPreferencesDataStore.kt`
3. Update `SettingsRepository` interface and implementation

## Dependency Injection Examples

### Providing a Repository
```kotlin
@Provides
@Singleton
fun provideBookRepository(
    bookDao: BookDao
): BookRepository {
    return BookRepositoryImpl(bookDao)
}
```

### Using a Use Case in ViewModel
```kotlin
@HiltViewModel
class LibraryViewModel @Inject constructor(
    private val searchBooksUseCase: SearchBooksUseCase
) : ViewModel() {
    fun search(query: String) {
        searchBooksUseCase(query).collect { ... }
    }
}
```

## Testing Guidelines

### Unit Testing Use Cases
```kotlin
@Test
fun `search use case returns books`() = runTest {
    val repo = FakeBookRepository()
    val useCase = SearchBooksUseCase(repo)
    useCase("test").collect { assert(it.isNotEmpty()) }
}
```

### Testing Composables
```kotlin
composeTestRule.setContent {
    MyScreen(viewModel)
}
composeTestRule.onNodeWithText("Submit").performClick()
```

## Common Issues and Solutions

### Hilt Not Injecting
- Ensure class is annotated with `@HiltViewModel` or `@AndroidEntryPoint`
- Check module is installed with `@InstallIn(SingletonComponent::class)`

### Room Database Not Building
- Verify entity annotations are correct
- Check foreign key constraints
- Ensure DAOs are abstract and methods are suspend or return Flow

### DataStore Not Working
- Verify proto file syntax
- Ensure DataStore is provided in module
- Check serializer configuration

## Code Style

- Use Kotlin 2.0 with Compose compiler plugin
- Follow Material Design 3 guidelines
- Use Detekt for code quality
- Write meaningful variable and function names
- Document complex logic

## Resources

- [Android Architecture Components](https://developer.android.com/topic/libraries/architecture)
- [Hilt Guide](https://developer.android.com/training/dependency-injection/hilt-android)
- [Room Guide](https://developer.android.com/topic/libraries/architecture/room)
- [Compose Navigation](https://developer.android.com/jetpack-compose/navigation)
