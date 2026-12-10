# Product brief — Pulse Glance

## Why

HEX and PulseChain holders check prices and chain health often. A phone home-screen widget (and Wear OS app) should show the same glance without unlocking a full wallet app.

## Brand

**Pulse Glance** (everyday name). Disk / GitHub may still use `pulse-hex-smartwatch`.

## What is real today

1. **Android phone app** — paste DexScreener link / contract / ticker into a watchlist. Premiers default: HEX, PLS, PLSX, INC, PRVX.
2. **Android home widget** — up to five watchlist coins + PulseChain heartbeat.
3. **Wear OS app** — standalone siloed APK; shows the phone-owned list when paired (MessageClient sync); tap Refresh for live quotes + chain age.
4. **Price strips** — USD price, 24h %, pair link (DexScreener).
5. **Optional desktop** — loopback face on the same JSON contract.

## Non-goals (v0)

- Wallet connect or signing
- Trading / swaps
- Always-on cloud backend
- Apple Watch (Mac-parked until an Xcode host is available)

## Data

One contract: `shared/glance.schema.json`. Phone / Wear refresh from DexScreener + PulseChain RPC; the phone widget displays cached strips. Phone is the source of truth for the watchlist and pushes it to a paired watch.
