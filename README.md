# Meal Fast - Android App

A native Android app for meal planning and shopping list generation, built with **Kotlin** and **Jetpack Compose**.

## Features

- 🍳 Browse and select recipes for breakfast, lunch, dinner, and snacks
- 📋 Automatic shopping list generation with aggregated ingredients
- 📄 Export and share shopping list as PDF
- ✨ Modern Material 3 UI with Jetpack Compose

## Tech Stack

| Technology | Purpose |
|------------|---------|
| **Kotlin** | Primary language |
| **Jetpack Compose** | Declarative UI |
| **Material 3** | Design system |
| **Navigation Compose** | Screen navigation |
| **Gson** | JSON parsing |
| **Android PDF API** | PDF generation |

## Project Architecture

```
app/src/main/java/com/mealfast/app/
├── MainActivity.kt              # App entry point
├── data/
│   ├── Recipe.kt                # Data models (Recipe, Ingredient, MealType, Nutrition)
│   ├── RecipeRepository.kt      # Loads built-in + JSON recipes
│   └── MealPlanState.kt         # State management (selected meals, recipes)
├── navigation/
│   └── NavGraph.kt              # Routes: Home → Recipes → Summary
└── ui/
    ├── screens/
    │   ├── HomeScreen.kt        # Landing page + meal type selection modal
    │   ├── RecipesScreen.kt     # Recipe browsing by meal type
    │   └── SummaryScreen.kt     # Meal plan summary + PDF export
    └── theme/
        ├── Color.kt             # Coral/turquoise palette
        ├── Theme.kt             # Material 3 theme
        └── Type.kt              # Typography
```

### Key Components

**Data Layer:**
- `Recipe.kt` - Data classes for recipes, ingredients, nutrition info
- `RecipeRepository.kt` - Loads 16 built-in recipes + external JSON files from `res/raw/`
- `MealPlanState.kt` - Manages selection state using Compose `mutableStateOf`

**UI Layer:**
- `HomeScreen` - Hero section with "Start Planning" button, opens meal type selection modal
- `RecipesScreen` - Displays recipes filtered by current meal type, step-through navigation
- `SummaryScreen` - Shows selected recipes, aggregated shopping list, PDF export button

**Navigation:**
- Uses Jetpack Navigation Compose with 3 routes: `home` → `recipes` → `summary`

## Prerequisites

- **Android Studio** Hedgehog (2023.1.1) or later
- **JDK 17** or later
- **Android SDK 34** (API Level 34)
- Android device/emulator running **Android 8.0+** (API 26+)

## Getting Started

### Using Android Studio (Recommended)

1. **Open the project**: File → Open → Select `MealPlannerApp` folder
2. **Wait for Gradle sync** to complete
3. **Connect your Android device** via USB with USB debugging enabled:
   - Enable Developer Options: Settings → About Phone → Tap "Build Number" 7 times
   - Enable USB Debugging: Settings → Developer Options → USB Debugging
4. **Run the app**: Click the green Run button (▶)

### Using Command Line

```bash
# Build debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug
```

## App Flow

1. **Home** → Tap "Start Planning" → Select meal types (breakfast, lunch, dinner, snacks)
2. **Recipes** → Browse recipes by meal type → Tap to add/remove from plan → Next
3. **Summary** → View selected recipes and shopping list → Export & Share PDF

## Troubleshooting

| Issue | Solution |
|-------|----------|
| Gradle sync fails | Run `./gradlew clean build` |
| Device not detected | Run `adb kill-server && adb start-server` |
| App crashes | Check `adb logcat \| grep mealfast` |

## License

MIT
