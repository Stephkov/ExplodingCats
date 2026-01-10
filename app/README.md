HW1 - Exploding Cats (Android)

A simple mobile game: move the cat between 5 lanes, avoid bombs, collect fish, and save high scores.
Includes leaderboard (Top 10) and score locations shown on Google Maps.

## Features
- 5 lanes movement (Buttons (fast and slow mode) or Sensor / Tilt mode)
- Falling obstacles: Bombs (lose life) and Fish (bonus score)
- 3 lives system + Game Over screen
- Top 10 leaderboard saved locally (SharedPreferencesV3 + Gson)
- Map view: zoom to score location on click

## Screens / Flow
Menu -> Game -> Game Over -> Save -> Leaderboard (List + Map)

## Tech
- Kotlin
- RecyclerView + Adapter
- Fragments (HighScoreFragment + MapFragment)
- Google Maps SDK
- SharedPreferences (JSON via Gson)
- Sensors: Accelerometer tilt detection

## How to run
1. Clone the repo
2. Open in Android Studio
3. Add your Google Maps API key (see "API Key" section)
4. Run on emulator or device

## API Key (Google Maps)
The API key is **not** committed to git.
Create `local.properties` entry:
MAPS_API_KEY=YOUR_KEY


