# EasyBank

Simple retail banking Android app built for the coding assignment using Kotlin, Jetpack Compose, Clean Architecture and MVVM.

## Features
- Splash screen using core-splashscreen. It stays on screen until DataStore returns the login flag so Login doesn't flash before Home.
- Login screen with input validation, show/hide password toggle, and mock login (testuser / Password123).
- Home screen fetches customer details from https://jsonplaceholder.typicode.com/users (first user) and shows 3 mocked accounts (Current, Savings, Credit Card). Handles loading, error, retry, and pull-to-refresh.
- Bottom navigation with Home, Payments (placeholder), Cards (placeholder), and Profile.
- Profile screen shows customer info, pull-to-refresh, and Logout.
- Session is saved with a single is_logged_in flag in Preferences DataStore.
- Follows system light/dark theme with a minimal blue and white palette.

## Architecture Using Clean with MVVM
Single app module organized into:
- data - DTOs (UserDto), UserMapper, repository implementations (LoginRepositoryImpl, UserRepositoryImpl, AccountRepositoryImpl)
- domain - models, repository interfaces, and use cases (LoginUseCase, GetUserUseCase, GetAccountsUseCase)
- network - UserApiService, NetworkChecker, NetworkResult, safeApiCall
- di - Hilt modules (NetworkModule, RepositoryModule)
- presentation - screens, ViewModels, UI states, shared components, navigation, and UserViewModel
- ui/theme - theme setup

## Tech choices
- Jetpack Compose
- Jetpack Navigation Compose with type-safe routes (kotlinx-serialization)
- Hilt
- Retrofit and OkHttp logging (debug builds only)
- Coroutines and StateFlow
- Preferences DataStore
- AndroidX Core SplashScreen
- JUnit 4, MockK, kotlinx-coroutines-test

Why I kept a few things simple:
- Shared UserViewModel scoped to MainTabContainer so Home and Profile share the fetched user without calling /users twice.
- Internet check is inside safeApiCall using ConnectivityManager so future API calls reuse the same check.

## How to run
1. Open the project in Android Studio and sync Gradle.
2. Run on an emulator or device.
3. Login with:
   - Username: testuser
   - Password: Password123

## Tests
Run unit tests with:
./gradlew testDebugUnitTest


## Known limitations
- Login and bank accounts are mocked locally.
- Payments and Cards are placeholder screens.
- JSONPlaceholder returns static data, so pull-to-refresh shows the same user.
