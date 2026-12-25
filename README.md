# TaskAppBackgroundNotifier

TaskAppBackgroundNotifier is an Android application designed to demonstrate the implementation of persistent, high-frequency background tasks. The app runs a background service that triggers a reminder notification exactly every 30 seconds, maintaining its state even if the device is rebooted.

## Core Features
*   **Foreground Service Execution**: Utilizes a foreground service (type: `specialUse`) to ensure the task runs continuously without being aggressively terminated by the Android system.
*   **Precise Periodic Tasks**: Achieves exact 30-second execution intervals using Kotlin Coroutines.
*   **CPU Wakefulness**: Employs a Partial WakeLock to prevent the device CPU from sleeping during active background tracking.
*   **Boot Persistence**: Automatically restores the service state upon device startup via a `BroadcastReceiver` listening for `BOOT_COMPLETED`.
*   **Declarative UI**: Features a modern, minimal user interface built with Jetpack Compose to toggle the service and manage permissions.

## Tech Stack
*   **Kotlin**: 2.2.10
*   **Android SDK**: Target 37, Minimum 26
*   **UI Toolkit**: Jetpack Compose

## Architectural Decisions

*   **Foreground Service vs WorkManager**: While `WorkManager` is the recommended standard for periodic background tasks, it enforces a strict minimum interval of 15 minutes between executions to preserve battery life. Because this application requires high-frequency executions (every 30 seconds), `WorkManager` is unsuitable. We bypassed this by using a Foreground Service with a `CoroutineScope` and a `PARTIAL_WAKE_LOCK`.
*   **SharedPreferences vs Room/DataStore**: The application only needs to persist a simple boolean state (whether the service is running) and an integer counter across reboots. Standard `SharedPreferences` provides lightweight key-value storage which is perfectly adequate for this scope, avoiding the boilerplate of setting up a full database.

## Known Limitations
*   **Permanent Notification**: As per Android's rules for background work, the OS mandates that a persistent ("sticky") notification is displayed in the notification drawer as long as the Foreground Service is running. This is expected and acceptable.
*   **Force Stop**: If the user goes into Android Settings and selects **"Force stop"** for the app, all background services and wake locks are instantly killed by the OS. The notifications will stop until the user manually launches the app again.
*   **OEM Battery Optimizations**: Certain phone manufacturers (like Xiaomi, Samsung, OnePlus) implement aggressive custom battery-saving measures. Even with a Foreground Service and WakeLock, the custom OS might forcefully close the app when the screen turns off. To prevent this, users on these devices may need to manually go to their battery settings and set the app to "Unrestricted".

## Setup & Installation
1. Clone the repository and open it in Android Studio.
2. Build and run the application on an emulator or physical device (API 26+).
3. Grant the `POST_NOTIFICATIONS` permission when prompted to allow the service to start.
