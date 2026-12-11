# 2W TPMS Monitor

Java Android app with simulated front/rear tyre pressure, status warning, and reset buttons.

## Upload to GitHub
1. Create a new empty GitHub repository (or one initialized with a README).
2. Extract this ZIP locally. Upload **all extracted files and folders**, including the hidden `.github` folder, into the repository root using Add file > Upload files. Commit to `main`.
3. Open the repository's **Actions** tab. Select **Build Android APK** and choose **Run workflow** (a push to main also starts a build).
4. Open the successful run, download the `2W-TPMS-debug-APK` artifact, and unzip it to obtain `app-debug.apk`.
5. Copy the APK to an Android device, allow installation from the file manager if prompted, and install it.

## Edit online
Repository > Code > Codespaces > Create codespace on main. Edit Java code and push changes to trigger a new build.

## Build locally if Android SDK and Gradle are configured
`gradle :app:assembleDebug`

This is a debug/demo APK only. It does not connect to a BLE TPMS sensor. Values and threshold are illustrative, not vehicle specifications.
