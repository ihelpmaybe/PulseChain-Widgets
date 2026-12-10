# PulseChain Widgets

Open-source **PulseChain / HEX** glances for your phone and watch. **MIT.**

| App | Platforms | What it does |
|-----|-----------|--------------|
| **Pulse Glance** | Android phone · Wear OS · *Apple (source)* | DexScreener watchlist prices (any coin) + PulseChain heartbeat |
| **Hex Countdown** | Android phone · Wear OS · *Apple (source)* | HEX stake maturity countdown + 14-day grace |

**Start here:** [USAGE.md](./USAGE.md) — install, add coins, widgets, Wear sync, Apple Watch build path.

Unofficial. Not financial advice. Not affiliated with HEX.COM, PulseChain, or Richard Heart.

---

## Install (Android phone)

APKs are sideloaded from GitHub Releases (not published by this project on the Play Store).

### 1. Download

Open the latest **[Release](https://github.com/ihelpmaybe/PulseChain-Widgets/releases/latest)** and download:

- `pulse-glance.apk` — prices widget (phone)
- `pulse-glance-wear.apk` — Wear OS / Galaxy Watch (when published in a release; also buildable from source)
- `hex-countdown.apk` — stake countdown widget (phone)
- `hex-countdown-wear.apk` — same countdown on Wear OS (when published; also buildable from source)

### 2. Allow install from this source

Open the downloaded file on the phone. If Android blocks it, allow installs from your browser / Files app for this one install.

### 3. Open the app once

- **Pulse Glance** — premiers are HEX, PLS, PLSX, INC, PRVX. Paste a DexScreener link, contract, or ticker to add more. Tap **Refresh** / **Sync to watch** as needed. Home widget shows **up to five** coins + Pulse status.
- **Hex Countdown** — paste a wallet address **or** import a HEX Watch maturity `.ics`, then refresh.

### 4. Add the home-screen widget

1. Long-press an empty spot on the home screen  
2. Tap **Widgets**  
3. Find **Pulse Glance** and/or **Hex Countdown**  
4. Drag onto the home screen and resize if you want  

You can install one app or both. Full steps: [USAGE.md](./USAGE.md).

### Wear OS

Build with `pulse-glance` → `-Target wear`, then sideload (`adb install` or `scripts/install-wear.ps1`). Details: [pulse-glance/README.md](./pulse-glance/README.md).

---

## iPhone / Apple Watch

Android APKs will not install on iPhone. This repo ships **Swift sources** under [`apple/`](./apple/):

- iPhone Pulse Glance + WidgetKit (five coins + Pulse)
- **Apple Watch** app + complications
- Hex Countdown iPhone + widget

Build on a **Mac with Xcode** — see [apple/README.md](./apple/README.md). Usage after install: [USAGE.md](./USAGE.md).

- **App Store:** submit builds yourself. Listing, privacy labels, and review are your responsibility.
- **Sideload:** use your own tooling. This project does not ship jailbreak tools or jailbreak how-tos.

---

## Publishing to Google Play (or other Android stores)

This project ships source + GitHub APKs under the **MIT License**. You may fork and **publish yourself**. You accept full responsibility for the listing, signing keys, store policies, privacy disclosures, and support.

## License

[MIT](./LICENSE) — use, modify, redistribute, and publish. Keep the copyright notice. No warranty.

## Build from source (Android)

Needs JDK 17+ and an Android SDK (`ANDROID_HOME` or `android/local.properties` → `sdk.dir`).

```powershell
# Pulse Glance (phone and/or Wear)
cd pulse-glance
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target phone
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target wear

# Hex Countdown (phone and/or Wear)
cd ..\hex-countdown
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target phone
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target wear
```

APK outputs:

- `pulse-glance/android/phone/build/outputs/apk/debug/phone-debug.apk`
- `pulse-glance/android/wear/build/outputs/apk/debug/wear-debug.apk`
- `hex-countdown/android/app/build/outputs/apk/debug/app-debug.apk`
- `hex-countdown/android/wear/build/outputs/apk/debug/wear-debug.apk`

Apple build: [apple/README.md](./apple/README.md).
