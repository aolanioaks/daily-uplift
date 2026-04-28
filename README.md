# Daily Uplift

Daily Uplift is a simple Android application built with Kotlin and Jetpack Compose. The app is designed to provide users with positive daily affirmations and allow them to save their favorite messages for motivation and encouragement.

## Features

- Enter your name to receive a personalized affirmation
- Generate random positive affirmations
- Save favorite affirmations
- Add your own custom affirmations
- Delete saved affirmations by tapping on them
- View total saved affirmations in the profile screen
- Bottom navigation between Home, Favorites, and Profile screens

## Technologies Used

- Kotlin
- Android Studio
- Jetpack Compose
- Navigation Component
- Material 3
- LazyColumn
- Multiple Activities

## Project Structure

### MainActivity
Handles the main app navigation and displays:
- Home Screen
- Favorites Screen
- Profile Screen

### AffirmationActivity
Displays the daily affirmation screen where users can:
- Generate new affirmations
- Save affirmations
- Return to the main app

## Navigation

The app uses:

- NavHost
- NavGraph
- Bottom Navigation Bar

Navigation tabs include:

- Home
- Favorites
- Profile

## How It Works

1. User enters their name on the Home screen
2. User clicks "Affirm Me"
3. App opens the affirmation screen
4. User can generate a new affirmation or save it
5. Saved affirmations appear in the Favorites screen
6. Users can also manually add their own affirmations



## Author

Aolani A. Oaks