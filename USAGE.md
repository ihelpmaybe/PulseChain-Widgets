# How to use PulseChain Widgets

Unofficial tools. **Not financial advice.** No seed phrases. No wallet signing.

---

## Pulse Glance

Shows **DexScreener** USD prices (and 24h change) for coins you pick, plus a simple **PulseChain** up/slow/down heartbeat.

**Default coins (premiers):** HEX, PLS, PLSX, INC, PRVX.  
You can add **any** coin DexScreener knows via link, contract address, or ticker.

### Android phone

1. Install `pulse-glance.apk` from [Releases](https://github.com/ihelpmaybe/PulseChain-Widgets/releases/latest) (or build from source).
2. Open **Pulse Glance** once.
3. Optional: paste a DexScreener URL, `0x…` contract, or ticker → **Add coin**.
4. Tap **Refresh** when you want fresh quotes.
5. Add the home-screen widget: long-press home → **Widgets** → **Pulse Glance** → drag on. Resize taller if you want more rows.
6. The widget shows **up to five** watchlist coins + Pulse status.

**Sync to Wear OS:** with the phone app and Wear app installed and the watch paired, tap **Sync to watch** (or open the watch app — it can request the list). The phone owns the list; the watch displays it.

### Wear OS / Galaxy Watch

1. Build or download the Wear APK (`pulse-glance-wear.apk` when published, or build with `-Target wear`).
2. Enable **Developer options** → **ADB debugging** / **Wireless debugging** on the watch.
3. Sideload with `adb install` (same Wi‑Fi as your PC). Helper: `pulse-glance/scripts/install-wear.ps1`.
4. Open **Pulse Glance** on the watch → **Refresh**.
5. Scroll the list for each coin. Quotes work standalone; the watchlist comes from the phone when synced.

### iPhone + Apple Watch

There is **no** prebuilt App Store binary from this project. You (or a friend with a Mac) build from [`apple/`](./apple/).

1. On a Mac: follow [`apple/README.md`](./apple/README.md) (`xcodegen` → Xcode → sign with your team).
2. Install **Pulse Glance** on iPhone.
3. Add the iOS home-screen widget (up to five coins + Pulse).
4. The Watch app embeds with the iPhone build. Open **Pulse Glance** on Apple Watch → **Refresh**.
5. On iPhone, use **Sync to Apple Watch** after changing the watchlist (WatchConnectivity).
6. Optional: add a Pulse Glance complication / Smart Stack widget on the watch face.

Apple Watch **source is complete enough to open on a Mac**; this Windows environment cannot compile or install it.

---

## Hex Countdown

Shows days left until a HEX stake **ends** (when you can start ending / unstake flow), plus the **14-day grace** window after that.

The phone owns the data. Wear OS shows the same “next stake” countdown after sync.

### Android phone

1. Install `hex-countdown.apk` from Releases (or build from source).
2. Open the app → paste a **public wallet address** **or** import a HEX Watch maturity `.ics`.
3. Tap **Save** / **Refresh**. Stakes are stored on the phone (no seed phrase).
4. Add the **Hex Countdown** home-screen widget.
5. Optional: tap **Sync to watch** when Wear Hex Countdown is installed and paired.
6. Optional: paste a **Custom RPC** URL for PulseChain and/or Ethereum at the bottom of the phone app (empty = public failover). Never put a personal node into the published repo files.

### Wear OS / Galaxy Watch

1. Build/install the Wear APK (`hex-countdown` → `-Target wear`, or `scripts/install-wear.ps1`).
2. Open **Hex Countdown** on the watch — it requests the phone snapshot (or use **Sync to watch** on the phone).
3. You’ll see days **until end**, or **grace left**, matching the phone tile.

### iPhone

Build from [`apple/`](./apple/) (Hex Countdown targets). Same Mac/Xcode path as Pulse Glance. (Watch face for Hex Countdown on Apple Watch is not shipped yet — phone widget only on Apple.)

---

## Privacy & safety

- Read-only market / chain data (DexScreener + public PulseChain RPC).
- No custody. No connect wallet. No tips collected by these widgets themselves.
- Token contract addresses in defaults are public premiers — not a personal portfolio.

## Build from source

See the root [README](./README.md) (Android) and [apple/README.md](./apple/README.md) (Apple).
