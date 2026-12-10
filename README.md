# PulseChain Widgets

Android **phone** home-screen widgets for PulseChain / HEX.

| App | Folder | What it does |
|-----|--------|--------------|
| **Pulse Glance** | `pulse-glance/` | DexScreener watchlist prices (any coin) + PulseChain heartbeat |
| **Hex Countdown** | `hex-countdown/` | HEX stake maturity countdown + 14-day grace |

Unofficial. Not financial advice. Not affiliated with HEX.COM, PulseChain, or Richard Heart.

## Build

Each app has its own Android tree. From that folder:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1
```

For Pulse Glance, target the phone APK:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target phone
```

Copy `android/local.properties.example` → `android/local.properties` (or create `local.properties`) and set `sdk.dir` to your Android SDK.

## APKs

- Glance: `pulse-glance/android/phone/build/outputs/apk/debug/phone-debug.apk`
- Countdown: `hex-countdown/android/app/build/outputs/apk/debug/app-debug.apk`
