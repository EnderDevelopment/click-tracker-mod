# CPS Counter Mod

A client-side Fabric mod for Minecraft 26.3 that shows a live clicks-per-second (CPS) HUD for left and right mouse click, with a fully customizable overlay: position, size, transparency, backdrop, toggle keybind, and user-defined click types so you decide which buttons and keyboard modifiers count as left or right clicks.

## Features
- Live CPS counters for left and right mouse click.
- Fully customizable HUD:
  - anchor (left/center/right x, top/center/bottom y) plus pixel offsets
  - text scale (1x, 2x, 3x, ...)
  - transparency (16-255 alpha)
  - optional translucent backdrop
  - toggle the whole HUD with a configurable key (unbound by default)
- Customizable click type definitions: map any physical mouse button (0 = left, 1 = right, 2 = middle, 3+ = side buttons) with optional keyboard modifiers (SHIFT=1, CTRL=2, ALT=4, SUPER=8) to a named click type, choose whether it counts as left CPS or right CPS and whether it is shown.
- Config file at `.minecraft/config/cpscounter.json`, reloadable in game with a configurable key.

## Install
1. Install the Fabric Loader for Minecraft 26.3 and the Fabric API mod.
2. Drop this mod's jar into your `mods` folder.
3. Launch the game. The HUD shows `LMB: n` / `RMB: n` at the top left.

## Use
1. Click normally in game or in any screen; the HUD updates live with clicks in the last second.
2. Edit `.minecraft/config/cpscounter.json` to change position (`anchorX`, `anchorY`, `offsetX`, `offsetY`), size (`hudScale`), transparency (`transparency`), backdrop (`background`) and on/off state (`enabled`).
3. Define custom click types in the `clickTypes` list, then press the reload key (bind it under Options > Controls > CPS Counter) to apply changes without restarting.
4. Bind "Toggle CPS HUD" to show or hide the overlay at any time.

Example click type config:
```json
"clickTypes": [
  { "label": "LMB", "button": 0, "requiredModifiers": 0,
    "countsAsLeft": true, "countsAsRight": false, "visible": true },
  { "label": "RMB", "button": 1, "requiredModifiers": 0,
    "countsAsLeft": false, "countsAsRight": true, "visible": true },
  { "label": "Shift-Click", "button": 0, "requiredModifiers": 1,
    "countsAsLeft": false, "countsAsRight": true, "visible": false }
]
```

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/ca1b06b8-2f35-4e04-8d35-640fc5ff7e1d?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=ca1b06b8-2f35-4e04-8d35-640fc5ff7e1d
