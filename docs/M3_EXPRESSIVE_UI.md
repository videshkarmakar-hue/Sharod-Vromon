# Material 3 Expressive UI — design brief

> **Launch behaviour (V5.1.1.28):** the app launches a minimalist native splash
> with one Get Started action, then opens the original full guide directly. The
> Material 3 shell described here remains built and installed but is not the
> launcher.

## Product task
Sharod Vromon is a pandal guide for Durga Puja in Kolkata. The primary task is to
decide where to go, find the pandal, open its transit notes and maps, and remember
what has been visited. Content is real catalogue data read from `PandalRepository`
and `ThemePandalRepository`; the full map/trail experience stays reachable through
**Open full guide**.

## Structure before styling
The app is a single browse screen — **Explore** — and always launches there.
There are no bottom tabs. The header has search and a Settings gear, and Settings
opens over Explore and returns with Back.

- Explore: scan a filtered list, search, detail, map, mark visited, contextual FAB.
  The filter slot is a scrolling row of 44dp icon pills: All, North, South,
  Bonedi Bari, Metro, Train, Visited and Toilets. Every pandal row and detail
  shows a toilet indicator when nearby toilets are recorded; the Visited pill
  replaces the old Trips tab and lists only pandals marked as visited.
- Settings: developer credits first, then appearance, interaction, data and about,
  including the update check and Open full guide.

## Semantic foundations
`com.example.ui.m3.Tokens` maps Material 3 roles into the native View layer:
primary/on-primary/primary-container, secondary, tertiary, error, success, visited,
surface and surface-container variants, on-surface, outlines, inverse roles.
Complete light and dark schemes are defined. Brand-preserving fallback colours are
used instead of dynamic colour so the Durga Puja identity stays stable.

Type roles: display, headline, title, body, label. Shape roles: 12 / 16 / 24 / 32 /
40 / pill. Spacing rhythm: 4 / 8 / 12 / 16 / 24 / 32 dp.

## Expressive decisions (each with a reason and fallback)

| Priority | Treatment | Reason | Fallback |
| --- | --- | --- | --- |
| Home destination | Display-size "Where to next?" | Makes orientation instant | Scales with font-size preference; wraps |
| Primary action | Filled pill button, one per screen | Unambiguous next step | Tonal/outlined variants for secondary actions |
| Featured pandal | Large `primaryContainer` card with extra-large shape | Signals the highest-value content | Plain container with same roles when text scales |
| Trail selection | Chips with an unmistakable selected state | Faster filtering than nested cards | Selected colour plus bold label, not colour alone |
| Explore primary action | FAB ("surprise me") | Contextual, one-tap discovery | Hides on detail/search; 56dp target |
| Navigation | Nav bar with an active indicator pill | Shows current destination | Label + icon state change when motion is reduced |
| Motion | 220–240 ms fade/rise on meaningful transitions only | Explains continuity without delay | `reduce_motion` or `anim_speed = 0` makes changes immediate |

No decorative gradients, glow, blur, oversized shadows or bouncy springs.

## Accessibility and states
- 48dp minimum for buttons and rows, 56dp FAB, readable label sizes.
- Content descriptions on icon-only controls.
- Empty, no-results, selected, pressed, visited and disabled states are implemented.
- Text scales with the app's `font_scale` preference; corners with `corner_radius`.
- Dark theme, reduced motion and haptics preferences are honoured.
- Each screen is built in a guarded shell: a failed screen shows a retry state
  instead of closing the app.

## Verification performed
- `tools/customization/build.ps1`: javac -> jar -> d8 -> baksmali, 84 smali files installed.
- `apktool b`, `zipalign -p -f 4`, `apksigner sign`, `apksigner verify`.
- `aapt2 dump badging`: package `com.aistudio.sharadiyabhromon.pkfwtg`,
  versionCode 5132, versionName V5.1.1.22, launcher `com.example.ui.m3.MaterialActivity`.

Not verified: on-device visual review, contrast measurement, large-text and RTL
passes. No emulator or adb device was available in this environment.
