# Status — Hex Countdown

## Mode

`face` — stake maturity + 14-day grace countdown (phone widget + Wear OS).

## Contract

- Paste wallet → same HEX reads as HEX Watch (`currentDay` / `stakeCount` / `stakeLists`)
- Or import HEX Watch maturity `.ics`
- Phone owns snapshot; **Sync to watch** / watch open pushes via Wear MessageClient
- No background RPC; widget paints cache; alarm only for next end/grace day
- PulseChain + Ethereum open stakes

## Verified

- 2026-12-10 — Sideloaded on a test phone. Demo wallet imported open stakes (PLS+ETH), headline days-to-end with grace +14d on each row. No background RPC.
- 2026-12-10 — Wear OS app + phone sync wired (build/install next on paired watch).

## Next

1. Optional: HSI stakes
2. Custom RPC file (empty shipped)
3. Apple Watch Hex Countdown (source TBD; phone Apple widget already exists)
