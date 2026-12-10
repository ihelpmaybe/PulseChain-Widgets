# Apple port — PulseChain Widgets

SwiftUI + **WidgetKit** + **watchOS** sources for Pulse Glance and Hex Countdown.

**Source only.** You need a **Mac with Xcode** to compile, sign, and install. There is no Windows build path and no prebuilt IPA from this project.

For everyday product steps (what buttons do, watchlists, widgets), start with the repo [USAGE.md](../USAGE.md).

---

## What ships in this folder

| Target | What the user gets |
|--------|--------------------|
| `PulseGlance` | iPhone app — manage watchlist, refresh quotes, **Sync to Apple Watch** |
| `PulseGlanceWidget` | iPhone home-screen widget — up to **five** coins + Pulse status |
| `PulseGlanceWatch` | Apple Watch app — scrollable price list, Refresh, splash while loading |
| `PulseGlanceWatchWidget` | Watch complications / Smart Stack |
| `HexCountdown` | iPhone app — stake maturity inputs |
| `HexCountdownWidget` | iPhone home-screen countdown widget |

Shared helpers: `Shared/`. Networking / DexScreener: `PulseGlance/GlanceClient.swift` (phone, widgets, and watch reuse it).

**Default watchlist (premiers):** HEX, PLS, PLSX, INC, PRVX — same as Android Pulse Glance. Add any DexScreener coin from the iPhone app.

**Phone → Watch list sync:** WatchConnectivity (`PhoneWatchSync` on iPhone, `WatchlistPull` on watch). The iPhone owns the list.

App Group: `group.com.ihelpmaybe.pulsechainwidgets` (apps + widgets share cached glance JSON).

---

## How to use (after you install a build)

### iPhone — Pulse Glance

1. Open **Pulse Glance**.
2. Premiers are already listed. To add a coin: paste a DexScreener link, `0x` contract, or ticker → **Add**.
3. **Refresh quotes** pulls live USD + 24h change.
4. **Reset premiers** restores the five defaults.
5. **Sync to Apple Watch** pushes the list to a paired watch.
6. Add the widget: long-press home → **Edit Home Screen** → **Add Widget** → **Pulse Glance**. Use a larger size for more rows.

### Apple Watch — Pulse Glance

1. Open **Pulse Glance** on the watch (installed with the iPhone app).
2. Wait for splash → list, or tap **Refresh**.
3. Scroll for each coin and Pulse status.
4. If the list looks wrong, sync again from the iPhone app while the watch is nearby and unlocked.

### Hex Countdown

Open the Hex Countdown iPhone app, paste a wallet (or use the flows the UI offers), refresh, then add the Hex Countdown widget.

---

## Build on a Mac

1. Install **Xcode** (16+ recommended) and accept the license.
2. Install [XcodeGen](https://github.com/yonaskolb/XcodeGen): `brew install xcodegen`
3. From this `apple/` folder:

```bash
xcodegen generate
open PulseChainWidgets.xcodeproj
```

4. In Xcode, set **Signing Team** on every target (your Apple ID; paid account for device + App Store).
5. Select the **PulseGlance** scheme → run on an iPhone simulator or device (Watch app embeds with it).
6. For watch-only debugging: select **PulseGlanceWatch** → Watch simulator or paired hardware.
7. First run: open the iPhone app once so the watchlist and App Group cache exist.

Without XcodeGen: create the six targets above manually and add the Swift files from each folder. Bundle IDs must match `project.yml`.

### Bundle IDs

| Target | Bundle ID |
|--------|-----------|
| PulseGlance | `com.ihelpmaybe.pulseglance` |
| PulseGlanceWidget | `com.ihelpmaybe.pulseglance.widget` |
| PulseGlanceWatch | `com.ihelpmaybe.pulseglance.watchkitapp` |
| PulseGlanceWatchWidget | `com.ihelpmaybe.pulseglance.watchkitapp.widget` |
| HexCountdown | `com.ihelpmaybe.hexcountdown` |
| HexCountdownWidget | `com.ihelpmaybe.hexcountdown.widget` |

---

## Honest limits

- Token **logos** on watch use letter monograms until you add PNG assets in Xcode.
- Layout and WatchConnectivity must be verified on a **real Mac + devices** — not verified from Windows.
- This project does not enroll you in Apple Developer, submit the App Store listing, or ship jailbreak tooling.

## App Store / sideload

- **App Store:** build and submit with **your** developer account. Privacy labels, screenshots, and review are your responsibility.
- **Sideload:** use tooling you already trust. No jailbreak instructions here.
- License: [MIT](../LICENSE) — keep the copyright notice.

## Not included

- Paid Apple Developer enrollment  
- Store screenshots / ASC metadata  
- Push notifications / always-on server  
- Wallet connect or signing
