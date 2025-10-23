# Step Counter App

A simple Android step counter application that uses the device's built-in step sensor to track steps.

## Features

- Real-time step counting using hardware sensor
- Clean and simple user interface
- Step reset functionality
- Permission handling for Android 10+ (Q and above)
- Works offline (no internet required)

## How It Works

The app uses the Android `TYPE_STEP_COUNTER` sensor which is a hardware-based sensor that counts the number of steps taken by the user. This sensor is more accurate than the `TYPE_STEP_DETECTOR` sensor as it accumulates steps over time.

## Requirements

- Android 5.0 (API level 21) or higher
- Device with built-in step counter sensor

## Installation

1. Clone or download the repository
2. Open the project in Android Studio
3. Build and run the application

## Usage

1. Launch the app
2. Grant the activity recognition permission when prompted (required for Android 10+)
3. The app will automatically start counting steps
4. Press the "Reset" button to reset the step count to zero

## Permissions

- `ACTIVITY_RECOGNITION`: Required to access step counting functionality on Android 10 and above

## Notes

- The step counter sensor may not be available on all devices
- Step counting accuracy depends on the device's hardware
- The app needs to be running (in foreground or background) to count steps
- Steps are counted even when the app is not actively running, as the sensor is managed by the system

## Project Structure

```
step-counter-app/
├── src/
│   ├── main/
│   │   ├── java/com/example/stepcounter/
│   │   │   └── MainActivity.java
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   └── activity_main.xml
│   │   │   └── values/
│   │   │       ├── colors.xml
│   │   │       ├── strings.xml
│   │   │       └── styles.xml
│   │   └── AndroidManifest.xml
├── build.gradle
└── README.md
```