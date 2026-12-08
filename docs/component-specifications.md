# Component Specifications — Quiet Neumorphism

This document defines measurable defaults. Platform components may impose different minimum dimensions or touch behaviour; use the larger or safer requirement.

## 1. Global measures

| Token | Default |
|---|---:|
| Screen horizontal inset (phone) | 16dp |
| Compact component gap | 8dp |
| Standard component gap | 12–16dp |
| Standard card padding | 16dp |
| Large panel padding | 20–24dp |
| Minimum Android touch target | 48 × 48dp |
| Minimum web touch target | 44 × 44 CSS px |
| Standard card radius | 16dp |
| Dialog radius | 24dp |
| Standard transition | 180ms |

Use the shared spacing and shape tokens. These are defaults, not permission to violate platform insets or content requirements.

## 2. Surface recipes

### QuietSurface
- Role: standard grouping surface.
- Fill: `surface`.
- Border: none by default; use `outlineVariant` for separation where needed.
- Shadow: none by default.
- Radius: 16dp.
- Padding: chosen by its content, commonly 16dp.
- Use for most content groups and repeated sections.

### QuietRaisedSurface
- Role: floating action container or a small number of elevated feature panels.
- Fill: `surfaceRaised`.
- Radius: 16–20dp.
- Elevation: shared low elevation.
- Highlight: optional and very subtle.
- Do not nest inside another raised surface.

### QuietInsetSurface
- Role: tactile input well or dedicated control group.
- Fill: `surfaceSunken`.
- Radius: 12–16dp.
- Use a subtle inset treatment, but provide a separate visible focus indicator.
- Do not use for every text field or list row.

## 3. Buttons

| Variant | Appearance | Usage |
|---|---|---|
| Primary | Filled `accent` with paired `onPrimary` | Main branded action |
| Secondary | Tonal surface or outline | Supporting action |
| Tertiary | Text or low-emphasis icon | De-emphasised action |
| Destructive | Semantic danger treatment | Destructive operation |

Defaults:
- Minimum height: 48dp.
- Minimum interactive width: 48dp.
- Horizontal content padding: 16–20dp.
- Radius: 12dp.
- Icon-to-label gap: 8dp.
- Pressed feedback: immediate subtle tonal or inset change.
- Focus feedback: visible 2dp-equivalent ring/outline with offset.
- Disabled state: reduce emphasis but keep label readable.

A primary button is not automatically the most colourful thing on every screen. Use it only for the screen's principal action.

## 4. Icon buttons

- Minimum hit target: 48 × 48dp even when the visible glyph is 20–24dp.
- Use the shared icon system and consistent stroke/fill weight.
- Icon-only controls need an accessible label.
- Distinguish selected state using a tonal background or explicit state indicator.
- Don't apply a raised shadow to every icon button.

## 5. Inputs

- Minimum height: 52dp as a design default; allow multiline inputs to grow.
- Radius: 12dp.
- Horizontal padding: 16dp.
- Use `surface` or `surfaceSunken` depending on context; do not make every input deeply inset.
- Labels should remain available when a value is entered.
- Focus: visible `focus` outline, not shadow alone.
- Error: use semantic danger plus explanatory text.
- Disabled: distinguish from editable controls without hiding the current value.

## 6. Lists and rows

- Use flat rows for repeated information.
- Minimum row height: 56–64dp depending on content; expandable rows grow naturally.
- Horizontal padding: 16dp.
- Vertical padding: 12dp.
- Avatar defaults: 40–48dp.
- Use `outlineVariant` or tonal grouping for separators; avoid card-per-row treatment.
- Keep trailing actions aligned and touch targets at least 48dp.
- Long labels may wrap or ellipsise according to importance; never truncate essential call/contact information without an alternative.

## 7. Navigation

- Active destination: clear accent indicator and accessible selected state.
- Inactive destinations: secondary text/icon colour with sufficient contrast.
- Navigation items need platform-compliant hit targets.
- Do not rely on icon tint alone to identify the selected destination.
- Preserve native back, gesture and system navigation expectations.

## 8. Dialogs and sheets

- Dialog radius: 24dp.
- Internal padding: 24dp (adapt for compact screens).
- Title: title-large/medium role.
- Body: body-medium/large role.
- Place primary action last in reading order and visually clear.
- Use the standard overlay/scrim token.
- Sheets must respect system bars, gesture navigation and keyboard insets.
- Keep decorative imagery out of confirmation, permission and urgent action dialogs.

## 9. Floating actions

- Standard FAB: platform default minimum (commonly 56dp).
- Use for one clearly dominant contextual action only.
- Use primary accent with its paired foreground.
- Do not let a FAB obscure scrolling content or navigation.

## 10. Calling and other critical controls

These are application-domain controls, not ordinary brand buttons.

For telephony interfaces:
- Answer: semantic success fill and paired foreground.
- Decline/hang up: semantic danger fill and paired foreground.
- Use familiar call icons and explicit accessibility labels.
- Use sufficiently large controls; 56–64dp visual diameter is a starting point, with at least a 48dp hit target.
- Keep the answer and decline actions clearly separated.
- Use neutral surfaces for mute, speaker, keypad, hold and other toggles.
- Selected mute/speaker/hold states need a persistent non-colour-only cue.
- Preserve Telecom call state, control availability, DTMF, audio-route and conference behaviour.
- Do not put decorative art behind urgent incoming-call actions.

The actual app may use different control dimensions to meet its existing interaction requirements. Do not change call semantics for aesthetic consistency.

## 11. State matrix

| State | Surface treatment | Additional requirement |
|---|---|---|
| Default | Normal surface and content roles | Clear affordance |
| Pressed | Slight tonal/inset change | Immediate feedback |
| Focused | Visible focus role/outline | Must work without shadow |
| Selected | Accent/tonal container | Persistent state cue |
| Disabled | Reduced emphasis | Remains legible and distinguishable |
| Loading | Stable control with progress | Prevent duplicate operation |
| Error | Danger role | Explain recovery |
| Success | Success role | Confirm meaning with text/icon/state |

## 12. Do not standardise away product meaning

A component specification is a shared default, not a reason to flatten every product into the same screen. A phone dialer, a journal, a task manager and a music controller can have different information density and domain-specific controls while sharing the same design language.
