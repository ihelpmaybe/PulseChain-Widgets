# Pulse Glance

Android phone widget + **Wear OS** app for PulseChain / HEX (and any DexScreener coin) prices.

Part of **[PulseChain Widgets](https://github.com/ihelpmaybe/PulseChain-Widgets)**.

No seed phrases. No signing. Unofficial. Not financial advice.

## Build

```powershell
# Phone home-screen widget
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target phone

# Wear OS (Galaxy Watch 4+ / other Wear OS 3+)
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target wear

# Both
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target all
```

APKs:

- `android/phone/build/outputs/apk/debug/phone-debug.apk`
- `android/wear/build/outputs/apk/debug/wear-debug.apk`

## Wear install (sideload)

1. On the watch: Settings → About → tap Software version 5× → Developer options → enable **ADB debugging** and **Wireless debugging**.
2. Pair/connect from a PC on the same Wi‑Fi (`adb pair` then `adb connect`).
3. `adb install android/wear/build/outputs/apk/debug/wear-debug.apk`
4. Open **Pulse Glance** on the watch → tap **Refresh**.

Standalone quotes work without a phone. With the phone app paired, **Sync to watch** (or open the watch app) loads the phone watchlist (premiers: HEX, PLS, PLSX, INC, PRVX — or any Dex coin you add). Home widget shows up to five coins + Pulse status.

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\install-wear.ps1
```

Helper script installs the Wear debug APK onto a connected `adb` watch.
