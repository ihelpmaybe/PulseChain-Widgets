# PulseChain Widgets

Android **phone** home-screen widgets + **Wear OS** Pulse Glance for PulseChain / HEX. **MIT open source.**

| App | What it does |
|-----|--------------|
| **Pulse Glance** | DexScreener watchlist prices (any coin) + PulseChain heartbeat — **phone widget + Wear OS** |
| **Hex Countdown** | HEX stake maturity countdown + 14-day grace |

Unofficial. Not financial advice. Not affiliated with HEX.COM, PulseChain, or Richard Heart.

## Install (Android phone)

These APKs are sideloaded from GitHub Releases (not published by this project on the Play Store).

### 1. Download the APKs

Open the latest **[Release](https://github.com/ihelpmaybe/PulseChain-Widgets/releases/latest)** and download:

- `pulse-glance.apk` — prices widget (phone)
- `pulse-glance-wear.apk` — prices on Wear OS / Galaxy Watch (when published)
- `hex-countdown.apk` — stake countdown widget

Wear builds also from source (`pulse-glance` → `-Target wear`) and sideload with `adb install` over wireless debugging.

### 2. Allow install from this source

On your phone, open the downloaded file. If Android blocks it, allow installs from your browser / Files app for this one install.

### 3. Open the app once

- **Pulse Glance** — paste a DexScreener link, contract, or ticker (defaults: HEX, PLS, PLSX, INC, PRVX), tap refresh / **Sync to watch** if needed. Home widget shows up to five coins + Pulse status.
- **Hex Countdown** — paste a wallet address **or** import a HEX Watch maturity `.ics`, then refresh.

### 4. Add the home-screen widget

1. Long-press an empty spot on the home screen  
2. Tap **Widgets**  
3. Find **Pulse Glance** and/or **Hex Countdown**  
4. Drag the widget onto the home screen and resize if you want  

You can install one app or both.

## iPhone / App Store

Android APKs will not install on iPhone. This repo also ships an **Apple (SwiftUI + WidgetKit) port** under [`apple/`](./apple/).

- Build on a **Mac with Xcode** (see [`apple/README.md`](./apple/README.md) — XcodeGen → open project → sign with your team).
- **App Store:** submit the builds yourself. Listing, privacy labels, and review are your responsibility.
- **Sideload:** use your own tooling if you choose. This project does not ship jailbreak tools or jailbreak how-tos.

## Publishing to Google Play (or other Android stores)

Same deal: this project ships source + GitHub APKs under the **MIT License**. You may fork, rebrand as allowed by the license, and **publish to the Play Store (or any store) yourself**. You accept full responsibility for the listing, signing keys, store policies, privacy disclosures, and support.

## License

[MIT](./LICENSE) — use, modify, redistribute, and publish. Keep the copyright notice. No warranty.

## Build from source (optional)

Needs JDK 17+ and an Android SDK (`ANDROID_HOME` or `android/local.properties` → `sdk.dir`).

```powershell
# Pulse Glance (phone and/or Wear)
cd pulse-glance
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target phone
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target wear

# Hex Countdown
cd ..\hex-countdown
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1
```

APK outputs:

- `pulse-glance/android/phone/build/outputs/apk/debug/phone-debug.apk`
- `pulse-glance/android/wear/build/outputs/apk/debug/wear-debug.apk`
- `hex-countdown/android/app/build/outputs/apk/debug/app-debug.apk`
