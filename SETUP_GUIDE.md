# Android Studio Setup Guide - Simple Steps

## Step 1: Install Prerequisites

Before opening the project, make sure you have:

### ✅ Android Studio Hedgehog or Later
- Download from: https://developer.android.com/studio
- Install with default settings

### ✅ JDK 17
- Android Studio usually includes JDK
- To verify: In Android Studio → **File** → **Project Structure** → **SDK Location**
- JDK Location should show version 17

### ✅ Android SDK API 24+
- Android Studio installs this automatically
- If needed: **Tools** → **SDK Manager** → Install API 24 or higher

---

## Step 2: Open Project in Android Studio

### Method 1: From Android Studio Welcome Screen
1. Launch Android Studio
2. Click **"Open"** button
3. Navigate to `C:\Users\kumar\OneDrive\Desktop\intern\sample-task-app`
4. Click **"OK"**

### Method 2: From Windows Explorer
1. Right-click on the `sample-task-app` folder
2. Look for **"Open Folder as Android Studio Project"** (if available)
3. Or just open Android Studio and use Method 1

---

## Step 3: Wait for Gradle Sync

When the project opens, Android Studio will automatically:

1. **Download Dependencies** (first time takes 5-10 minutes)
   - You'll see a progress bar at the bottom
   - Status: "Gradle: Resolving dependencies..."

2. **Index Files** (takes 1-2 minutes)
   - Status: "Indexing..."

3. **Build the Project**
   - Wait until you see **"BUILD SUCCESSFUL"** in the Build tab

### ⚠️ If Sync Fails:
- Click the **"Sync Project with Gradle Files"** button (elephant icon with blue arrow)
- Or: **File** → **Sync Project with Gradle Files**

---

## Step 4: Select Build Configuration

At the top of Android Studio, you should see a dropdown:

1. Look for the configuration dropdown (next to the Run button ▶️)
2. Make sure **"androidApp"** is selected
3. If it says "Select Configuration", click and choose **"androidApp"**

---

## Step 5: Set Up Emulator (Virtual Device)

### Option A: Use Existing Emulator
1. Click the **Device Manager** icon (phone icon on right sidebar)
2. If an emulator exists, click ▶️ to start it

### Option B: Create New Emulator
1. Click **Device Manager** (phone icon)
2. Click **"Create Device"**
3. Select **"Pixel 5"** or any phone
4. Click **"Next"**
5. Select **"Tiramisu"** (API 33) or **"UpsideDownCake"** (API 34)
6. Click **"Download"** if needed
7. Click **"Next"** → **"Finish"**
8. Click ▶️ to start the emulator

### Option C: Use Physical Device
1. Enable **Developer Options** on your Android phone:
   - Go to Settings → About Phone
   - Tap "Build Number" 7 times
2. Enable **USB Debugging**:
   - Settings → Developer Options → USB Debugging → ON
3. Connect phone via USB
4. Allow debugging on the phone when prompted

---

## Step 6: Run the App

1. Make sure emulator is running OR phone is connected
2. Click the green **Run** button ▶️ (or press **Shift+F10**)
3. Select your device from the list
4. Click **"OK"**

The app will:
- Build (first time: 2-3 minutes)
- Install on device/emulator
- Launch automatically

---

## Step 7: Grant Permissions

When the app first runs, you'll need to grant permissions:

1. App launches → shows Start Screen
2. When you try to record audio or capture photo:
   - Tap **"Allow"** for microphone permission
   - Tap **"Allow"** for camera permission

---

## Common Issues & Fixes

### ❌ "Gradle sync failed"
**Fix:**
```
1. File → Invalidate Caches → Invalidate and Restart
2. Wait for restart
3. Let Gradle sync again
```

### ❌ "Could not find or load main class"
**Fix:**
```
1. Build → Clean Project
2. Build → Rebuild Project
```

### ❌ "No connected devices"
**Fix:**
```
1. For emulator: Device Manager → Start emulator
2. For physical device: Check USB connection and USB debugging
```

### ❌ "Insufficient storage" on emulator
**Fix:**
```
1. Device Manager → Click ⚙️ next to emulator
2. Show Advanced Settings
3. Increase Internal Storage to 4GB+
```

### ❌ Build takes forever
**Fix:**
```
1. Close other applications
2. File → Settings → Build, Execution, Deployment → Compiler
3. Check "Compile independent modules in parallel"
4. Increase "Heap size" to 4096 MB
```

---

## Understanding the Project Structure

Once opened, you'll see:

```
sample-task-app/
├── 📁 androidApp/          ← Android application
│   └── MainActivity.kt      (App entry point)
│
├── 📁 shared/              ← Common code (UI + logic)
│   ├── 📁 commonMain/
│   │   ├── data/           (Task models & storage)
│   │   ├── ui/             (All screens)
│   │   └── platform/       (Audio recorder interface)
│   └── 📁 androidMain/
│       └── platform/       (Android audio recorder)
│
└── 📁 Gradle files         ← Configuration
```

---

## Quick Test Run

After the app launches:

1. **Start Screen** → Click "Start Sample Task"
2. **Noise Test** → Click "Start Test" → Wait for result → "Proceed to Tasks"
3. **Task Selection** → Click "Text Reading Task"
4. **Text Reading** → Press and hold mic button for 10-15 seconds → Release → Check all boxes → Submit
5. **Back at Selection** → Click "View Task History"
6. **See your completed task!**

---

## Next Steps

- Explore the code in `shared/src/commonMain/kotlin/com/sampletask/ui/screens/`
- Modify the UI colors or text
- Add more features!

---

## Need Help?

- Android Studio documentation: https://developer.android.com/studio/intro
- Kotlin Multiplatform docs: https://kotlinlang.org/docs/multiplatform.html
- Compose Multiplatform: https://www.jetbrains.com/lp/compose-multiplatform/

Happy coding! 🚀
