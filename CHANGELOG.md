# VEXORA 0.0.3 — Feature Preview 3

## Implemented in this pass
- Added Ambiance module and settings: custom fog toggle, density, fog colour, sky colour, and Abyss/Aurora/Caustics/Space/Vanilla preset selector. These are UI/config controls; world-renderer effects are not connected yet.
- Target HUD: Old/New labels, smoother circular HP indicator, rounded Old HP bar, and mouse-wheel scale adjustment while chat/editor is open and cursor is over the HUD.
- HUD: inventory item counts, thinner armour durability line, existing draggable positions retained; editor drag handles are invisible.
- ClickGUI: scroll viewport scissor clipping and hitbox clipping to stop content/clicks escaping the panel.
- Liquid Glass opacity reduced to restore a more transparent surface. Actual scene blur is not implemented.
- Main menu buttons now animate on hover and are drawn procedurally rather than as a static background image.
- Kept rounded slider controls.

## Not yet implemented / limitations
- Ambiance controls currently store settings only; fog/sky rendering hooks are still placeholders.
- The initial Mojang loading overlay still appears before VEXORA because the current supported TitleScreen event runs after that overlay.
- VEXORA splash progress is still a client presentation sequence, not the real resource reload progress.
- FullBright still uses the vanilla gamma ceiling (1.0); a verified beyond-gamma renderer hook is not included.
- Liquid Glass has translucency but no framebuffer blur.
- The New Target HUD shows a custom held-item label, not a real sword/item icon.
- Gradle/Minecraft build and in-game behaviour have not been verified in this environment.
