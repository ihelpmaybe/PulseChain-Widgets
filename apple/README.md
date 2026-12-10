# Apple port — PulseChain Widgets

SwiftUI + **WidgetKit** source for:

- **Pulse Glance** — home-screen widget + small config app (DexScreener prices)
- **Hex Countdown** — home-screen widget + small config app (HEX stake maturity + 14-day grace)

This tree is **source only**. It is built on a **Mac with Xcode**. This Windows desk does not compile or sign iOS apps.

## What you get

| Target | Role |
|--------|------|
| `PulseGlance` | iOS app — paste Dex link / contract / ticker |
| `PulseGlanceWidget` | WidgetKit extension — prices + Pulse heartbeat |
| `HexCountdown` | iOS app — paste wallet |
| `HexCountdownWidget` | WidgetKit extension — days to end / grace |

Shared math/RPC live under `Shared/`.

## Build on a Mac

1. Install **Xcode** (16+ recommended) and accept the license.
2. Optional but easy: [XcodeGen](https://github.com/yonaskolb/XcodeGen)  
   `brew install xcodegen`
3. From this `apple/` folder:

```bash
xcodegen generate
open PulseChainWidgets.xcodeproj
```

4. In Xcode, pick a team for signing (your Apple ID / paid developer account for device + App Store).
5. Run **PulseGlance** or **HexCountdown** on a simulator or device.
6. Long-press the home screen → **Edit Home Screen** → **Add Widget** → add the matching widget.

App Group (both apps): `group.com.ihelpmaybe.pulsechainwidgets` — widgets read the same cached JSON the apps write.

If you skip XcodeGen, create two iOS App targets + two Widget Extension targets and add the Swift files from each folder (same bundle IDs as `project.yml`).

## Sideload / jailbreak / App Store

- **App Store:** fork or clone, build with your developer account, submit **yourself**. Listing, privacy nutrition labels, and review are your responsibility.
- **Sideload:** use whatever tooling you already trust (AltStore, TrollStore, enterprise, etc.). This project does **not** ship jailbreak tools or step-by-step jailbreak instructions.
- **MIT License** still applies — keep the copyright notice.

## Not included

- Paid Apple Developer enrollment  
- Store screenshots / ASC metadata  
- Push notifications / always-on server  
- Wallet signing (read-only)
