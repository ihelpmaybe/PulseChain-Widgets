# Status — Hex Countdown

## Mode

`face` — stake maturity + 14-day grace countdown widget.

## Contract

- Paste wallet → same HEX reads as HEX Watch (`currentDay` / `stakeCount` / `stakeLists`)
- Or import HEX Watch maturity `.ics`
- No background RPC; widget paints cache; alarm only for next end/grace day
- PulseChain + Ethereum open stakes

## Verified

- 2026-12-10 — Sideloaded on a test phone. Demo wallet imported open stakes (PLS+ETH), headline days-to-end with grace +14d on each row. No background RPC.

## Next

1. Optional: HSI stakes
2. Custom RPC file (empty shipped)
3. Home-screen widget add (user)
