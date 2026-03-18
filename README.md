🎬 RetroFlix 📽️
RetroFlix is a premium movie rental and explorer Android application built with a modern, high-contrast Retro Yellow & Black aesthetic. It provides a seamless experience for discovering movies, viewing their deep-dive synopses, and managing a rental cart.

RetroFlix UI

✨ Features
🚀 Movie Explorer: Browse a rich grid of movies with posters and IMDb ratings.
📖 Movie Details: Immersive detail screen with dynamic synopsis, immersive posters, and full-bleed gradients.
🛒 Smart Cart: Manage your movie rentals with CRUD operations (Add, Remove, Adjust Days).
🕰️ Rental Persistence: Offline-first support using Room database ensures your cart is always available.
🔔 Proactive Reminders: Background sync using WorkManager to notify you about your active movie rentals.
🔌 Resilient Networking: Retrofit with GSON for API communication, featuring smart fallback logic if the movie server is unreachable.
🛠️ Technology Stack
UI Framework: Jetpack Compose (100% Declarative UI)
Theme: Material Design 3 (Custom Yellow & Black Color System)
Architecture: MVVM (Model-View-ViewModel) + Clean Repo Pattern
Persistence: Room Database
Networking: Retrofit + GSON
Image Loading: Coil
Background Work: WorkManager
Navigation: Navigation Compose
Threading: Kotlin Coroutines & Flow
🏗️ Architecture Design
The app follows the MVVM architecture for separation of concerns and testability:

View: Jetpack Compose screens (MovieScreen, MovieDetailsScreen, RentalScreen).
ViewModel: MovieViewModel manages state and exposes StateFlow to the UI.
Repository: MovieRepository acts as a single source of truth, balancing remote API calls and local Room data.
Local Data: Room Entities, DAOs, and Database for persistent movie cart management.
Remote Data: Retrofit API Service for movie discovery.
🚦 Getting Started
Prerequisites
Android Studio (Hedgehog or newer recommended)
Minimum SDK: Android 24 (Nougat)
JDK: Version 17 or newer
Setup Instructions
Clone the project into Android Studio.
Wait for Gradle Sync to finish.
Ensure your gradle.properties points to a valid Java SDK.
Hit the Run button to deploy on an emulator or physical device.
🎨 UI Aesthetics
Background: Pure Black (#000000)
Primary Color: Retro Yellow (#FFFFD700)
Style: High-contrast, glassmorphism overlays, and monospace typography for a premium "vintage-futuristic" feel.
Developed with ❤️ as a high-performance, modern Android experience.
