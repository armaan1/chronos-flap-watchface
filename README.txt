Chronos Flap — Samsung Galaxy Watch 7 (44mm) Watch Face Package
==============================================================

Target Device: Samsung Galaxy Watch 7 44mm (480 x 480 px, Wear OS 5+)
Format:        Wear OS Watch Face Format (WFF) v2 (Code-less XML)
Active Theme:  matte-charcoal
Time Format:   12H (Leading zero on)
Measured AOD:  2.2% On-Pixel Ratio (Within 15% AMOLED target)

Option 1 — Build APK in the Cloud with GitHub Actions (No Android Studio needed)
--------------------------------------------------------------------------------
1. Create a new empty repository on GitHub (e.g. chronos-flap-watchface).
2. Push all unzipped files (including the hidden .github/ folder!) to the repo:
   git init
   git add .
   git commit -m "Initial Chronos Flap watch face"
   git branch -M main
   git remote add origin https://github.com/<YOUR_USER>/<YOUR_REPO>.git
   git push -u origin main
3. Open the "Actions" tab on GitHub -> click "Build Galaxy Watch 7 APK".
   (It automatically fetches BarlowCondensed-Bold.ttf and compiles the APK.)
4. When the run finishes (~1-2 min), download "chronos-flap-watch7-apk" from Artifacts
   and unzip it to get app-debug.apk.
5. Install onto your Galaxy Watch 7 via Wireless Debugging + ADB (or Bugjaeger/Wear Installer):
   adb pair <WATCH_IP>:<PAIRING_PORT>
   adb connect <WATCH_IP>:<MAIN_PORT>
   adb install -r app-debug.apk

Option 2 — Build Locally with Android Studio
--------------------------------------------
1. Unzip this folder and open it directly in Android Studio (File -> Open).
2. Download Barlow Condensed from Google Fonts, rename BarlowCondensed-Bold.ttf
   to lowercase "barlow_condensed_bold.ttf", and place it in:
   app/src/main/res/font/barlow_condensed_bold.ttf
3. Click Build -> Build Bundle(s) / APK(s) -> Build APK(s) or run:
   ./gradlew assembleDebug

Active Hex Palette Reference (for Samsung Watch Face Studio)
------------------------------------------------------------
- Dial Background: #000000
- Card Top Flap:   #24262B
- Card Bottom:     #1C1E22
- Hinge Line:      #0B0C0E
- Digit Ink:       #F2F0EB
- Complication:    #9AA0AA
- Accent:          #E29A3E
