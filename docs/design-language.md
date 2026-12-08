# Quiet Neumorphism — Design Language

**Status:** v1.0  
**Scope:** Shared visual and interaction language for multiple personal apps  
**Themes:** Washi (light) and Moonlit Ink (dark)

## 1. Design intent

The design language combines two influences:

1. **Restrained neumorphism:** tactile surfaces, gentle elevation, soft inset controls and quiet depth.
2. **Japanese-inspired ink-wash atmosphere:** warm paper, plum-blossom tones, expressive dark branches, pale reflections, asymmetry and deliberate empty space.

The result should feel calm, intimate, thoughtful and refined. It should not look like a generic neumorphic dashboard, a literal traditional painting, or a decorative wallpaper with controls placed on top.

### Experience principles

- **Stillness:** remove unnecessary visual noise; give content room to breathe.
- **Nature:** favour organic details, softened edges and restrained botanical colour.
- **Tactility:** make controls feel tangible through subtle light, shadow and surface changes.
- **Clarity:** preserve strong information hierarchy, legible type and obvious actions.
- **Continuity:** every app should feel like part of the same family, even when its purpose and information architecture differ.

## 2. Theme identity

### Washi — light

Washi is the daytime expression. It uses warm parchment and ivory rather than stark white, soft charcoal rather than pure black, and dusty plum as a measured accent.

Use it for a quiet, paper-like interface with delicate tonal separation. Surfaces may feel softly pressed or raised, but they should remain clean and readable.

### Moonlit Ink — dark

Moonlit Ink is the evening expression. It uses warm charcoal rather than pure black, muted moonlight text rather than white, and faded blossom accents rather than saturated red or pink.

Dark mode is designed independently. Retain warmth and atmosphere; do not invert every light-theme value or add bright outlines to simulate depth.

## 3. Colour system

The semantic tokens in `tokens/ui-tokens.json` are authoritative. The following values establish the initial palette.

### Washi

| Token | Value | Intended use |
|---|---|---|
| `color.background` | `#F1EDE3` | Main app canvas; warm paper |
| `color.surface` | `#F7F3EB` | Standard cards and panels |
| `color.surfaceRaised` | `#FAF7F0` | Raised or floating surfaces |
| `color.surfaceSunken` | `#E7E0D7` | Inset fields and recessed controls |
| `color.textPrimary` | `#343333` | Main text and headings |
| `color.textSecondary` | `#6C625C` | Supporting text |
| `color.textMuted` | `#88817B` | Decorative or low-priority labels; verify contrast before use for meaningful text |
| `color.accent` | `#8C4550` | Primary accent and key actions |
| `color.accentSoft` | `#A66A70` | Secondary blossom accent |
| `color.accentDeep` | `#633B43` | Deep wine accent |
| `color.blush` | `#D9B5AD` | Soft decorative highlight |
| `color.sage` | `#B6B8AE` | Quiet supporting accent |
| `color.border` | `#D9D1C6` | Subtle separation and control boundaries |

### Moonlit Ink

| Token | Value | Intended use |
|---|---|---|
| `color.background` | `#201E1E` | Main app canvas; warm night charcoal |
| `color.surface` | `#292626` | Standard cards and panels |
| `color.surfaceRaised` | `#332E2F` | Raised or floating surfaces |
| `color.surfaceSunken` | `#171516` | Inset fields and recessed controls |
| `color.textPrimary` | `#E9E1D9` | Main text; warm moonlight |
| `color.textSecondary` | `#ADA39F` | Supporting text |
| `color.textMuted` | `#837A78` | Decorative or low-priority labels; verify contrast before use for meaningful text |
| `color.accent` | `#B77D83` | Primary accent and key actions |
| `color.accentSoft` | `#A66A70` | Secondary blossom accent |
| `color.accentDeep` | `#75444D` | Deep wine accent |
| `color.blush` | `#D9A2A5` | Soft decorative highlight |
| `color.sage` | `#89938A` | Quiet supporting accent |
| `color.border` | `#403A3A` | Subtle separation and control boundaries |

### Colour rules

- The palette is intentionally muted. Avoid adding saturated blue, purple, neon or pure red as routine brand colours.
- Use the plum accent to guide attention, not to colour every icon, label or button.
- Use semantic status colours only when meaning requires them. They must remain distinguishable in both themes and should be tuned to meet contrast requirements.
- Do not communicate status using colour alone; pair colour with text, iconography or another clear cue.
- Keep backgrounds visually quiet. Large gradients and textures must not reduce content contrast.
- The palette values are starting tokens, not permission to ignore contrast testing. Where a token fails for a specific text size or surface, select an accessible semantic variant and record the change here.

## 4. Composition, spacing and shape

### Layout

- Design mobile-first, then expand for larger screens.
- Use generous negative space and clear grouping.
- Prefer asymmetrical balance over rigid decoration, but keep functional alignment predictable.
- Keep primary actions close to the content they affect.
- Avoid filling every region. Empty space is an intentional part of the identity.
- Keep information density appropriate to the task; a calling, calendar or settings screen may be denser than a journal or home screen without losing the visual language.

### Spacing

Use the shared 4-point rhythm: 4, 8, 12, 16, 24, 32, 48 and 64. Prefer these values over arbitrary spacing. Use 16–24 as common internal card padding, adjusted for platform and density.

### Corner radii

- Small controls: 8–12.
- Standard controls and cards: 16.
- Large panels and sheets: 20–24.
- Pills and circular icon controls: full radius.

Avoid rounding every container indiscriminately. Use shape to express grouping and hierarchy.

## 5. Neumorphism and surface depth

Neumorphism is a surface treatment, not the primary navigation or hierarchy system.

### Surface rules

- Use a small tonal difference between a surface and its background.
- Raised surfaces may use one soft highlight and one soft shadow.
- Sunken surfaces use a restrained inset treatment.
- Keep shadows broad, low-opacity and close to the surface.
- Use a subtle border when tonal separation alone is insufficient.
- Avoid multiple nested layers of neumorphic cards. One meaningful elevation level is usually enough.
- Do not apply heavy drop shadows to every list row, chip, icon or text field.
- Never use shadow as the only focus, selection, boundary or clickability indicator.

### Washi depth

Use warm, low-contrast grey-beige shadow tones. Highlights should feel like ambient light on paper, not glossy plastic.

### Moonlit Ink depth

Use deep charcoal shadows and a very faint upper-left highlight. Surface separation should come primarily from small tonal shifts, with a fine border when needed. Avoid bright glowing edges.

### Controls

- A pressed button may move visually toward an inset state or become slightly darker.
- A selected control needs an explicit selected cue in addition to depth.
- Focus must have a clear visible indicator that works for keyboard and assistive technology users.
- Disabled controls must remain understandable; do not rely on very low opacity alone.

## 6. Typography

Typography should feel quiet and editorial without compromising speed of reading.

- Use a clean, highly legible sans-serif for body copy, labels, navigation, forms and controls.
- A restrained serif may be used for occasional display headings or reflective content. It is optional, not a requirement for every app.
- Keep functional text visually consistent across the app family.
- Use weight, size and spacing to establish hierarchy before adding colour.
- Avoid ultra-light weights for small text.
- Keep line lengths comfortable and allow text to scale without clipping.
- Use platform-native font scaling and fallback behaviour.
- Decorative calligraphy or CJK glyphs must not be invented as ornament. Use non-Latin text only when it is meaningful, correctly written and appropriate to the product.

## 7. Illustration, imagery and texture

The reference image's atmosphere comes from pale paper, delicate plum branches, a resting animal, water reflection and vertical negative space. Translate these qualities into interface accents rather than reproducing the full illustration on every screen.

### Appropriate uses

- A small botanical detail in a home-screen header.
- An ink-wash illustration in an empty state or onboarding moment.
- A subtle reflection or mist motif in a hero panel.
- Very light paper texture on a large, quiet background.
- A restrained blossom mark for a selected state or seasonal accent.

### Avoid

- Full-screen busy illustrations behind working content.
- Repeating the same blossom motif on every card.
- Decorative elements that look like buttons but are not interactive.
- Strong texture beneath small text.
- Random decorative characters or text with unknown meaning.
- Artwork that competes with functional controls.

Illustrations should use the current theme's tonal range. In dark mode, the artwork should appear as moonlit ink, not as a bright image pasted onto a black card.

## 8. Component patterns

These rules apply across apps. Product-specific information architecture may differ, but component behaviour and styling should remain recognisably related.

### Cards and panels

- Use the standard surface token for ordinary content groups.
- Reserve raised treatment for important groupings or floating content.
- Use consistent padding and radius.
- Keep card titles, metadata and actions in a predictable hierarchy.
- Prefer flat list rows when many repeated items appear; do not turn every row into a floating card.

### Buttons

- **Primary:** filled semantic accent with readable text and a clear pressed state.
- **Secondary:** tonal or outlined treatment with enough contrast to remain discoverable.
- **Tertiary:** text or icon action for low-emphasis tasks.
- Keep button labels concise and action-oriented.
- Icon-only buttons require an accessible name and a sufficiently large hit area.
- Avoid using neumorphic shadows as the only indication that something is a button.

### Inputs

- Use a clear field boundary in both themes.
- Provide distinct default, focused, filled, error and disabled states.
- Focus should be visible without relying exclusively on colour or shadow.
- Keep labels persistent where placeholder-only labelling could cause ambiguity.
- Error messages should explain how to recover.

### Navigation

- Keep destinations predictable and easy to scan.
- Use the plum accent for the active destination or indicator; keep inactive destinations quiet but legible.
- Avoid excessive decorative icons or labels.
- Preserve platform navigation expectations.

### Dialogs, sheets and popups

- Prioritise the message, then the primary action, then secondary actions.
- Use a raised surface, clear separation and a restrained dim layer.
- Do not overuse ornamental shadows or background illustrations.
- Preserve platform conventions for permissions, confirmation dialogs and system-owned surfaces.

### Notifications

- Make source, message and time easy to scan.
- Establish a clear priority hierarchy.
- Use accent colour only for meaningful emphasis.
- Avoid decorative artwork in compact notification content.
- On mobile platforms, respect system notification layout, permission and interaction rules.

### Empty states

- A small ink-wash illustration may be used when it adds warmth.
- Explain what is absent and what the user can do next.
- Keep the next action visually clear.
- Do not use artwork as a substitute for helpful text.

## 9. Motion and interaction

Motion should be gentle, intentional and brief. The interface should feel responsive, not sleepy.

- Use short transitions for control feedback, generally around 120–200 ms.
- Use around 180–260 ms for small panel or navigation transitions when appropriate.
- Reserve longer motion for meaningful scene changes, onboarding or illustration moments.
- Prefer soft ease-out for entrances and ease-in for exits.
- Avoid springy, bouncy or exaggerated motion as a default.
- Provide immediate feedback for taps and form actions.
- Support reduced-motion preferences. When reduced motion is enabled, remove nonessential movement and use simple state changes or fades.
- Do not delay a functional action to complete a decorative animation.

## 10. Accessibility and usability

Accessibility is part of the visual language, not a later polish pass.

- Meet WCAG AA contrast as the default target: 4.5:1 for normal text and 3:1 for large text and meaningful non-text UI boundaries or indicators.
- Re-check contrast for every theme and every semantic state. Do not assume muted palette colours are automatically accessible.
- Ensure focus is visible and not represented by colour alone.
- Use platform-appropriate touch targets. Target at least 48 dp for Android touch controls and at least 44 CSS px for web touch controls where practical.
- Support keyboard operation, screen readers, semantic labels and logical reading order.
- Do not rely on colour, shadow, shape or animation alone to communicate important meaning.
- Support text enlargement and avoid fixed-height text containers that clip content.
- Respect reduced-motion and platform accessibility settings.
- Check that error, warning, selected and disabled states remain understandable in both themes.

## 11. Cross-app consistency

The apps may have different purposes, workflows and levels of information density. They should still share:

- The Washi and Moonlit Ink themes.
- The same semantic colour, type, spacing, radius and motion tokens.
- A consistent vocabulary for cards, buttons, inputs, navigation, dialogs and notifications.
- The same restrained use of illustration and texture.
- Consistent focus, pressed, disabled, error and success feedback.

An app may add a specialised component when its domain requires it. Start from an existing pattern, reuse semantic tokens, and document the new shared pattern before it spreads to other apps.

## 12. Implementation checklist

Before shipping a screen or component:

- [ ] Washi and Moonlit Ink both work; neither is a simple inversion of the other.
- [ ] Semantic tokens are used instead of local hard-coded palette values.
- [ ] Typography hierarchy is clear and remains legible at larger text sizes.
- [ ] Spacing, radius and elevation follow the shared system.
- [ ] Neumorphic depth is restrained and never carries meaning by itself.
- [ ] Primary and secondary actions are visually distinct.
- [ ] Default, focused, pressed, selected, disabled and error states are covered where applicable.
- [ ] Contrast is verified on real component surfaces in both themes.
- [ ] Touch targets, screen-reader labels and keyboard focus are checked.
- [ ] Motion respects reduced-motion preferences.
- [ ] Artwork and texture do not obstruct content or controls.
- [ ] Any new shared pattern or token is documented and added to both token representations.

## 13. Decisions and open implementation choices

This v1.0 specification defines the visual direction and semantic palette. It intentionally does not lock every app to one framework, component library, icon pack or font file. Each app may use its native technology while mapping to the same semantic tokens.

When a specific app requires a platform adaptation, keep the underlying design intent and accessibility intact, and record the deviation in that app's documentation.
