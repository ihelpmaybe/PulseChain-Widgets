# Hex Countdown

Android phone app + home-screen widget + **Wear OS** app for HEX stake maturity + 14-day grace.

Part of **[PulseChain Widgets](https://github.com/ihelpmaybe/PulseChain-Widgets)**.

**How to use:** [USAGE.md](../USAGE.md)

- Paste a wallet or import a HEX Watch maturity `.ics` on the **phone**
- Phone stores open stakes and shows days until **end** (then grace)
- **Sync to watch** pushes that snapshot to Wear OS — same next-maturity face
- Optional **Custom RPC** fields on the phone (shipped `rpc.json` stays empty)
- No background RPC — refresh on paste, Refresh, or maturity/grace alarm
- Unofficial. Not financial advice.

## Build

```powershell
# Phone
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target phone

# Wear OS
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target wear

# Both
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\build-apk.ps1 -Target all
```

APKs:

- `android/app/build/outputs/apk/debug/app-debug.apk`
- `android/wear/build/outputs/apk/debug/wear-debug.apk`

## Wear install

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\install-wear.ps1
```

Then open **Hex Countdown** on the watch (or tap **Sync to watch** on the phone).
