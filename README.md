# 💻 Habit Tracker

**Habit Tracker** is an Android application designed to help you build and track habits, monitor your progress with detailed statistics and tools, manage your time with timers and stopwatches, and stay on track with customizable notifications. It features an intuitive, customizable interface along with cloud backup and sync support.

## 📘 Table of Contents

- [Tech Stack](#-tech-stack)
- [Key Features & Highlights](#-key-features--highlights)
- [Getting the App](#-getting-the-app)
- [Setup & Requirements](#-setup--requirements)
- [Project Structure & Module Docs](#-project-structure--module-docs)
- [How to Use](#-how-to-use)

## 🛠️ Tech Stack

- **UI & Architecture:** Jetpack Compose, Type-Safe Navigation, MVVM
- **Asynchronous & Background:** Kotlin Coroutines, Foreground Service
- **Local Storage & DI:** Room, DataStore, Dagger-Hilt
- **Scheduling & Auth:** AlarmManager, Credential Manager
- **Firebase:** Firebase Auth, Firebase Crashlytics, Firebase Analytics, Firebase Firestore

## ✨ Key Features & Highlights

- **Multiple Themes:** 8 color themes available (and counting).
- **Localization:** English and Spanish support powered by `stringResources`.
- **Customizable Week Start:** Choose which day of the week your calendar/week starts on.
- **Timer Overlay:** Configure a floating overlay on top of other apps while running a timer.

## 📲 Getting the App

- Available on Google Play: `[XX]`

## ⚙️ Setup & Requirements

If you want to clone and build the project locally:

1. Clone the repository.
2. Create a Firebase project and place your own `google-services.json` file inside the `app/` directory to enable Firebase services.
3. Open the project in **Android Studio** (JDK 17+ recommended), sync Gradle, and run the app.

## 📁 Project Structure & Module Docs

Each module contains its own dedicated `README.md` with technical details:

- **`build-logic/`** — Custom Gradle build conventions and plugins ([README](build-logic/convention/README.md))
- **`app/`** — Application entry point, navigation shell, and app-level wiring ([README](app/README.md))
- **`core/`** — Shared infrastructure and business logic modules:
    - `alarmManager` ([README](core/alarmManager/README.md))
    - `analytics` ([README](core/analytics/README.md))
    - `authentication` ([README](core/authentication/README.md))
    - `datastore` ([README](core/datastore/README.md))
    - `domain` ([README](core/domain/README.md))
    - `firestore` ([README](core/firestore/README.md))
    - `language` ([README](core/language/README.md))
    - `room` ([README](core/room/README.md))
    - `stopWatch` ([README](core/stopWatch/README.md))
    - `ui` ([README](core/ui/README.md))
- **`feature/`** — Feature-specific UI and presentation modules:
  - `addHabit` ([README](feature/addHabit/README.md))
  - `habit` ([README](feature/habit/README.md))
  - `logIn` ([README](feature/logIn/README.md))
  - `save` ([README](feature/save/README.md))
  - `settings` ([README](feature/settings/README.md))
  - `statistics` ([README](feature/statistics/README.md))
  - `timer` ([README](feature/timer/README.md))

## 🚀 How to Use

- **Create a habit:** Tap the button in the bottom-left corner, enter at least the habit name and target count, and configure any additional parameters.
- **Log progress:** Tap the `+` button on a habit and select the date to record completions for any day.
- **Track statistics:** Open the statistics screen to view your overall progress across all habits since day one.
- **Use timers and stopwatches:** Go to the timer screen to set up stopwatches, countdown timers, or interval timers. Link a timer to a habit to log your progress afterward.
- **Settings, cloud sync, and legal info:** In the settings screen, switch themes, sign in to back up and transfer your data across devices, contact the developer by email to report issues, or review the Privacy Policy and Terms of Use.
