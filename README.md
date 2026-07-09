# Camera Flip Android App

A minimal Android app using CameraX to display a live camera preview with horizontal flip/mirror functionality.

## Architecture

### MVVM Pattern
- **MainActivity**: Handles UI interactions and permissions
- **CameraViewModel**: Manages CameraX lifecycle and flip state
- **LiveData**: Reactive state management for flip state

### Key Components

1. **CameraX Integration**
   - Uses CameraSelector.DEFAULT_BACK_CAMERA
   - Preview use case for live camera feed
   - ProcessCameraProvider for lifecycle management

2. **Flip Implementation**
   - Horizontal flip achieved via `previewView.scaleX = -1`
   - State persisted in ViewModel LiveData
   - Instant visual feedback

3. **Permissions Handling**
   - Uses ActivityResultContracts for runtime permissions
   - Graceful fallback when permission denied
   - Pre-flight check on app launch

## Project Structure

```
Camera Flip/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/cameraflip/
│   │   │   ├── MainActivity.kt           # UI & permissions
│   │   │   └── CameraViewModel.kt        # CameraX logic
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   └── activity_main.xml     # UI layout
│   │   │   └── values/
│   │   │       ├── colors.xml
│   │   │       ├── strings.xml
│   │   │       └── themes.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

## Dependencies

```gradle
// CameraX (1.3.1)
- camera-core
- camera-camera2
- camera-lifecycle
- camera-view

// AndroidX
- core-ktx
- lifecycle-runtime-ktx
- activity-ktx
- appcompat
- constraintlayout

// UI
- material
```

## How It Works

1. **App Launch** → Permission check
2. **Permission Granted** → CameraX initialization
3. **Preview Started** → Live camera feed displayed
4. **Flip Button Pressed** → ViewModel updates state → Preview scaleX toggles between -1 and 1

## Build Requirements

- Min SDK: 21 (Android 5.0)
- Target SDK: 34 (Android 14)
- Compile SDK: 34
- Kotlin: 1.9.20
- AGP: 8.2.0

---

## GitHub Actions - Auto Build APK

This project includes GitHub Actions workflow for automatic APK building.

### Setup Instructions:

1. **Create GitHub Repository:**
   ```bash
   cd D:\app-flip
   git init
   git add .
   git commit -m "Initial commit"
   # Create repo on GitHub first, then:
   git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
   git push -u origin main
   ```

2. **Automatic Build Triggers:**
   - On push to `main`/`master` branch
   - On pull requests
   - Manual trigger from Actions tab

3. **Download APK:**
   - Go to your repository on GitHub
   - Click **Actions** tab
   - Select the latest workflow run
   - Download `app-debug.apk` from Artifacts

4. **Manual Trigger:**
   - Go to **Actions** tab
   - Select "Build Android APK"
   - Click **Run workflow**

### Workflow Features:
- ✅ Automatic debug APK build
- ✅ 30-day artifact retention
- ✅ Automatic releases on main branch pushes
- ✅ No local Android Studio needed
