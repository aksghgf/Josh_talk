# Sample Task Recording App

A Kotlin Multiplatform Mobile (KMM) + Compose Multiplatform (CMP) application for recording sample tasks with audio and photo capture capabilities.

## Features

- **Text Reading Task**: Read passages from DummyJSON API with audio recording
- **Image Description Task**: Describe images with voice recording
- **Photo Capture Task**: Capture photos and provide audio/text descriptions
- **Task History**: View all completed tasks with duration tracking
- **Noise Test**: Check ambient noise level before recording

## Project Structure

```
sample-task-app/
├── shared/                 # Shared KMM module
│   ├── commonMain/        # Platform-agnostic code
│   │   ├── data/          # Data models and repository
│   │   ├── ui/            # Compose UI screens and components
│   │   └── platform/      # Platform interfaces
│   └── androidMain/       # Android-specific implementations
└── androidApp/            # Android application module
```

## Requirements

- Android Studio Hedgehog or later
- JDK 17
- Android SDK API 24+
- Kotlin 1.9.20

## Setup

1. Open the project in Android Studio
2. Sync Gradle files
3. Run the `androidApp` configuration

## Permissions

The app requires the following permissions:
- `RECORD_AUDIO` - For audio recording
- `CAMERA` - For photo capture tasks
- Storage permissions for saving media files

## Architecture

- **Data Layer**: TaskRepository manages task storage and retrieval
- **UI Layer**: Compose Multiplatform screens with Material 3 design
- **Platform Layer**: Android-specific implementations for audio recording and camera

## Dependencies

- Compose Multiplatform 1.5.11
- Kotlinx Coroutines 1.7.3
- Ktor Client 2.3.5 (for API calls)
- CameraX (Android)
- Material 3

## API Integration

Uses [DummyJSON Products API](https://dummyjson.com/products) for text reading content.

## Development Status

This is a prototype implementation with simulated audio recording and camera features. For production use, implement:
- Actual MediaRecorder integration with context injection
- CameraX full implementation
- Persistent storage (SQLDelight/Room)
- Permission runtime requests
- Audio playback functionality
