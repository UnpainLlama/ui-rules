# Colour System — Quiet Neumorphism

**Canonical values:** `tokens/ui-tokens.json`  
**Platform adapter:** `tokens/ui-tokens.css` and `tokens/android/QuietNeumorphismTokens.kt`

## 1. Semantic roles

Use semantic names in application code. Do not reference palette names such as "plum", "stone" or raw hex values directly from screen components.

| Semantic role | Meaning |
|---|---|
| background | App/page canvas |
| surface | Standard content surface |
| surfaceRaised | Floating or intentionally elevated surface |
| surfaceSunken | Recessed input/control well |
| textPrimary | Main content text |
| textSecondary | Supporting text |
| textMuted | Meaningful low-emphasis text; still needs readable contrast |
| accent | Brand accent and selected state |
| accentSoft | Secondary decorative accent; not default body text |
| accentDeep | Deep brand tone for specific contrast-safe uses |
| border | Quiet separation |
| outline | Clear control boundary |
| focus | Keyboard/accessibility focus indicator |
| success / warning / danger | Semantic status colours |
| onSuccess / onWarning / onDanger | Foregrounds paired with semantic status surfaces |

## 2. Core palette

### Washi

| Role | Hex |
|---|---|
| Background | `#F1EDE3` |
| Surface | `#F7F3EB` |
| Raised surface | `#FAF7F0` |
| Sunken surface | `#E7E0D7` |
| Primary text | `#343333` |
| Secondary / muted text | `#6C625C` |
| Accent | `#8C4550` |
| Soft accent | `#A66A70` |
| Deep accent | `#633B43` |
| Blush | `#D9B5AD` |
| Sage | `#B6B8AE` |
| Border | `#D9D1C6` |
| Strong outline | `#756D66` |
| Focus | `#8C4550` |
| Success | `#526C5B` |
| Warning | `#8B672F` |
| Danger | `#984E4E` |

### Moonlit Ink

| Role | Hex |
|---|---|
| Background | `#201E1E` |
| Surface | `#292626` |
| Raised surface | `#332E2F` |
| Sunken surface | `#171516` |
| Primary text | `#E9E1D9` |
| Secondary / muted text | `#ADA39F` |
| Accent | `#D9A2A5` |
| Soft accent | `#B77D83` |
| Deep accent | `#75444D` |
| Blush | `#D9A2A5` |
| Sage | `#89938A` |
| Border | `#403A3A` |
| Strong outline | `#B3A6A0` |
| Focus | `#D9A2A5` |
| Success | `#91B99A` |
| Warning | `#C6A16B` |
| Danger | `#D08A86` |

## 3. Foreground pairs

Use these pairs for filled semantic surfaces:

| Theme | Surface | Foreground |
|---|---|---|
| Washi | Primary `#8C4550` | White `#FFFFFF` |
| Washi | Success `#526C5B` | White `#FFFFFF` |
| Washi | Warning `#8B672F` | White `#FFFFFF` |
| Washi | Danger `#984E4E` | White `#FFFFFF` |
| Moonlit Ink | Primary `#D9A2A5` | Deep plum `#38232A` |
| Moonlit Ink | Success `#91B99A` | Deep green `#1E3025` |
| Moonlit Ink | Warning `#C6A16B` | Deep brown `#302719` |
| Moonlit Ink | Danger `#D08A86` | Deep red `#351D1D` |

These selected pairs are above 4.5:1 contrast. They do not prove every possible use of the colours is compliant. Re-check actual text size, opacity, overlay, state and background at implementation time.

## 4. Material 3 mapping

The complete `material3` object in JSON is the role mapping to use when implementing Material 3. Do not let Android wallpaper dynamic colour silently replace this palette.

Important mapping notes:

- Use `primary` for branded primary actions and selected indicators.
- Use `secondary` and `tertiary` for supporting emphasis, not as additional competing brand accents.
- Use `error` for error semantics; don't use it for every destructive action where platform convention calls for a specific treatment.
- Use `surfaceContainer*` roles for tonal grouping. They are not a mandate to turn every list row into a card.
- Use `outline` for boundaries that need to be perceivable. `outlineVariant` is for quiet separators.
- Use `inverseSurface` only for genuinely inverse surfaces, such as a temporary high-priority message.
- Keep `on*` foreground roles paired with their corresponding fill/container role.

## 5. Contrast policy

- Normal text: 4.5:1 minimum.
- Large text: 3:1 minimum.
- Meaningful non-text control boundaries and visual state indicators: 3:1 target against adjacent colours.
- Disabled components may be exempt from WCAG contrast requirements, but should remain understandable and should not become invisible.
- Shadows and low-opacity separators are not substitutes for contrast.
- Do not apply alpha to a token and assume its original contrast remains valid.
- Test gradients and image overlays at their weakest-contrast point.

A contrast test should use the resolved final foreground and final composited background, not just raw token values.

## 6. Status and calling colours

Call answer/decline controls have stronger recognition requirements than ordinary branded actions.

- Answer/success uses the semantic success pair.
- Decline/error uses the semantic danger pair.
- Do not recolour answer and decline controls to plum merely to match the brand.
- Pair colour with a familiar icon, accessible label and consistent placement.
- Do not use colour as the only indication of the call state.

## 7. Dynamic colour

The default for branded applications is fixed Washi/Moonlit Ink. A product may optionally offer wallpaper-derived dynamic colour as a separate user choice, but it must not be the default and must not silently replace the brand palette.

When dynamic colour is offered:
- keep the Washi/Moonlit themes available;
- do not mix dynamic primary with fixed supporting surfaces in a way that breaks harmony or contrast;
- test all generated roles and both light/dark variants.

## 8. Token updates

When changing a colour:
1. Update `tokens/ui-tokens.json`.
2. Update CSS and Kotlin adapters.
3. Re-check every foreground pair in both themes.
4. Update this document if semantic intent changes.
5. Attach light and dark previews to the change.
