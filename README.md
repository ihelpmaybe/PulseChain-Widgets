# PulseChain Widgets

Android **phone** home-screen widgets for PulseChain / HEX.

| App | What it does |
|-----|--------------|
| **Pulse Glance** | DexScreener watchlist prices (any coin) + PulseChain heartbeat |
| **Hex Countdown** | HEX stake maturity countdown + 14-day grace |

Unofficial. Not financial advice. Not affiliated with HEX.COM, PulseChain, or Richard Heart.

## Install (phone)

These are sideloaded Android apps (not on the Play Store yet).

### 1. Download the APKs

Open the latest **[Release](https://github.com/ihelpmaybe/PulseChain-Widgets/releases/latest)** and download:

- `pulse-glance.apk` — prices widget
- `hex-countdown.apk` — stake countdown widget

### 2. Allow install from this source

On your phone, open the downloaded file. If Android blocks it, allow installs from your browser / Files app for this one install.

### 3. Open the app once

- **Pulse Glance** — paste a DexScreener link, contract, or ticker (defaults include HEX + PLS), tap refresh if needed.
- **Hex Countdown** — paste a wallet address **or** import a HEX Watch maturity `.ics`, then refresh.

### 4. Add the home-screen widget

1. Long-press an empty spot on the home screen  
2. Tap **Widgets**  
3. Find **Pulse Glance** and/or **Hex Countdown**  
4. Drag the widget onto the home screen and resize if you want  

You can install one app or both.

## Build from source (optional)

Needs JDK 17+ and an Android SDK (`ANDROID_HOME` or `android/local.properties` → `sdk.dir`).

```powershell
# Pulse Glance
cd pulse-glance
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target phone

# Hex Countdown
cd ..\hex-countdown
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1
```

APK outputs:

- `pulse-glance/android/phone/build/outputs/apk/debug/phone-debug.apk`
- `hex-countdown/android/app/build/outputs/apk/debug/app-debug.apk`
