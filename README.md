# ಜೇನು ಗುಂಪು – Jenu Gumpu 🍯

**Honey Producers' Collective App**  
An Android application for tribal and rural honey hunters in Karnataka, India.

## Features
- **Landing Screen** – App branding, login/register CTAs
- **Local Authentication** – Email/password stored securely on-device (SharedPreferences)
- **Dashboard** – 6 feature modules in a card layout
- **Harvest Log** – Record honey collection with date, location, quantity (Room DB)
- **Honey Grading** – Quality guide with moisture levels and color grading
- **Price Monitor** – Retail vs wholesale pricing with market data
- **Batch Tracker** – Auto-generate batch IDs, store batch history
- **Profit Calculator** – Revenue, cost, and profit estimation
- **Collective Stock** – Total stock aggregation from all entries
- **Kannada Support** – Full Kannada localization (values-kn/)

## Tech Stack
- Kotlin + Jetpack Compose
- Material 3 UI
- MVVM + Hilt DI
- Room Database
- Local Auth (SharedPreferences — no Firebase needed)
- Navigation Component

> ✅ No Firebase. No internet permission. Fully offline app.

## Setup Instructions

### 1. Gradle Wrapper JAR
The `gradle/wrapper/gradle-wrapper.jar` is not bundled due to binary size.
Run the included helper:
```bash
bash setup.sh
```
Or just open in Android Studio — it will download Gradle automatically.

### 2. Build & Run
```bash
./gradlew assembleDebug
```

## Project Structure
```
app/src/main/java/com/jenugumpu/
├── data/
│   ├── local/
│   │   ├── dao/       (Room DAOs)
│   │   ├── entity/    (Room entities)
│   │   └── JenuGumpuDatabase.kt
│   └── repository/    (Data repositories)
├── di/                (Hilt modules)
├── navigation/        (NavHost, routes)
├── ui/
│   ├── components/    (Reusable composables)
│   ├── screens/       (All app screens)
│   └── theme/         (Colors, Typography, Theme)
├── utils/             (BatchIdGenerator, LocalAuthHelper)
├── viewmodel/         (MVVM ViewModels)
├── JenuGumpuApp.kt
└── MainActivity.kt
```
