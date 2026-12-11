# AI Photo Editor by BT Media Tech

Android starter project for the selected AI Photo Editor app.

## Current build
- White and blue Jetpack Compose home screen
- Five selected AI tool entry points
- Android photo picker
- Guest-first account placeholder
- Home / History / Account navigation shell
- GitHub Actions workflow to build a debug APK

## Important status
This is **Phase 1 (UI starter)**. The buttons and photo picker work, but AI transformations are not connected yet. No image is uploaded or modified by this build. Google Sign-In, cloud sync, local edit history, AdMob, subscriptions and the production AI backend are not implemented yet.

## Build in GitHub
1. Create a new GitHub repository named `ai-photo-editor`.
2. Upload the contents of this folder to the repository root.
3. Open **Actions** and run **Build Android APK** (or push to `main`).
4. Download the `AI-Photo-Editor-debug-apk` artifact after the workflow succeeds.

Package: `com.bt.aiphotoeditor`  
Minimum Android: 7.0 (API 24)  
Version: `1.0.0`

## Next integration required
Select an AI image-processing provider and configure a secure backend. API keys must not be placed in the Android app. The app should send requests to a backend that holds the secret key and applies usage limits.
