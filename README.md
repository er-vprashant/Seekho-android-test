# Seekho Android Test

A small Android app that shows **Top Anime** and a **Detail** screen using the Jikan API (MyAnimeList).

## Features

- Top anime feed (Discovery-style UI)
- Pagination (loads more as you scroll)
- Anime detail page with trailer playback when a direct playable URL is available
- Offline-first caching with Room
- Light/Dark theme toggle in the app bar

## Tech Stack

- **Kotlin**
- **Jetpack Compose (Material 3)**
- **Navigation Compose**
- **Retrofit + Moshi** (networking)
- **Room** (local cache)
- **Hilt** (dependency injection)
- **Coroutines + Flow**
- **Coil** (image loading)
- **Media3 / ExoPlayer** (video playback)

## Architecture

- MVVM-ish UI layer (`ui/*`)
- Domain layer (`domain/*`) with use-cases
- Data layer (`data/*`) with Retrofit API + Room DAO

## Build & Run

1. Open the project in Android Studio
2. Sync Gradle
3. Run the `app` configuration on an emulator or device

## Notes

- API: https://docs.api.jikan.moe/
- Pagination is driven by scroll position and appends results into the local Room cache.
