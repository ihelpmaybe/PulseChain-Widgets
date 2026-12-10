# Product brief — Pulse Glance

## Why

HEX and PulseChain holders check prices and chain health often. A phone home-screen widget should show the same glance without unlocking a full wallet app.

## Brand

**Pulse Glance** (everyday name). Disk / GitHub may still use `pulse-hex-smartwatch`.

## What is real today

1. **Android phone app** — paste DexScreener link / contract / ticker into a watchlist.
2. **Android home widget** — first two slots + PulseChain heartbeat.
3. **HEX / PLS strips** — USD price, 24h %, pair link (defaults; any Dex coin works).
4. **Optional desktop** — loopback face on the same JSON contract.

## Not the ship

Wear OS and Apple Watch trees are leftover scaffold. Do not present this product as a smartwatch app until those faces are actually finished and installable.

## Non-goals (v0)

- Wallet connect or signing
- Trading / swaps
- Always-on cloud backend
- Treating Wear / Apple scaffold as a finished product

## Data

One contract: `shared/glance.schema.json`. Phone (and optional desktop) refresh; the widget displays cached strips.
