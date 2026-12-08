# Quiet Neumorphism — Design Language

**Version:** 1.1  
**Status:** Shared design-system specification  
**Themes:** Washi (light) and Moonlit Ink (dark)  
**Scope:** Multiple personal applications and their platform-native implementations

## 1. Identity

Quiet Neumorphism is a calm, tactile design language. It combines:

- restrained neumorphism: subtle surface elevation, shallow inset treatments and soft tonal transitions;
- an ink-wash atmosphere: warm paper, charcoal, mist, muted plum and organic visual balance;
- modern utility: clear information hierarchy, dependable controls, readable typography and familiar platform behaviour.

The supplied visual reference informs the *mood*, not a mandatory set of pictures. The identity should remain recognisable when all illustrations are removed. It is carried by the colour relationships, material surfaces, typography, spacing, composition and motion.

### Explicit non-requirements

- No cat, blossom, branch, water-reflection or landscape illustration is required.
- Do not repeat a decorative motif on every screen.
- Do not use calligraphy or Japanese characters as meaningless decoration.
- Do not place full-screen artwork behind operational controls.
- Do not make every component look raised, inflated or pressed out of the background.

Art and texture may be used only when a product-specific screen has a clear reason for them, such as onboarding, a deliberate home-screen moment or a useful empty state.

## 2. Experience principles

### Stillness
Remove avoidable visual noise. Give important content room to breathe, but do not sacrifice information density where a task needs it.

### Tactility
Use subtle surface differences and restrained elevation to make an interface feel tangible. Feedback must remain visible without shadows.

### Restraint
Use plum as a recognisable accent, not a universal tint for every icon and action. Keep most surfaces neutral.

### Clarity
A user must understand the hierarchy, the action and its state without interpreting decoration.

### Continuity
Different apps may have different structures, but should share the same semantic roles, token values, component grammar and interaction feedback.

### Platform respect
The design language adapts to each platform. It must not interfere with operating-system-owned UI or established interaction patterns.

## 3. Theme identities

### Washi

Washi is the light expression. The canvas is warm parchment (`#F1EDE3`), cards and controls use soft ivory, text is deep charcoal, and plum accents provide a restrained point of focus.

It should feel paper-like but not textured by default. Use tonal surface separation before shadows.

### Moonlit Ink

Moonlit Ink is the dark expression. The canvas is warm charcoal (`#201E1E`), surfaces rise through a narrow charcoal range, text is warm moonlight, and the accent is a softened blush-plum.

It should feel quiet and atmospheric, not black, glossy or neon. Dark mode must have its own accessible surface and foreground values.

## 4. Visual hierarchy

Use this order of emphasis:

1. Primary content and primary task.
2. Primary action or current state.
3. Secondary content and supporting actions.
4. Decorative detail, only where justified.

The accent colour is not a substitute for hierarchy. Use size, weight, placement, grouping and spacing first.

Avoid dense collections of floating cards. Repeated data should usually be presented in calm, well-aligned lists with subtle separators.

## 5. Layout and spacing

- Design mobile-first, then expand responsively.
- Use the shared 4-point spacing rhythm: 4, 8, 12, 16, 24, 32, 48 and 64.
- Common card padding is 16dp/px-equivalent; use 20–24 for large, calm panels and 12 for compact groups.
- Use 16 as a common screen-edge inset on phones, adjusted for platform safe areas and foldable/tablet layouts.
- Keep text line lengths comfortable.
- Allow content to scroll rather than clipping or forcing small fixed-height layouts.
- Avoid filling every region; empty space is an intentional tool, not a fixed quota.
- Respect platform insets, display cutouts, gesture areas and keyboard insets.

## 6. Shape language

Use shape to communicate grouping and function, not as decoration.

| Token | Value | Typical use |
|---|---:|---|
| `radius.sm` | 8 | Small controls, compact chips |
| `radius.md` | 12 | Buttons, fields, small panels |
| `radius.lg` | 16 | Standard cards, grouped sections |
| `radius.xl` | 20 | Large cards, sheets |
| `radius.2xl` | 24 | Dialogs and large feature panels |
| `radius.pill` | 999 | Pills and capsule actions |
| `radius.round` | 50% | Circular avatars and controls |

Do not round every container to the same large radius. Use a consistent component token rather than choosing an arbitrary radius per screen.

## 7. Colour

Use semantic roles from `tokens/ui-tokens.json`. The complete palette and Material 3 mapping are specified in [`color-system.md`](./color-system.md).

- Use `background` for the app canvas.
- Use `surface` for ordinary content groups.
- Use `surfaceRaised` only when a component needs actual elevation.
- Use `surfaceSunken` for purposeful recessed controls, not every input.
- Use `textPrimary` and `textSecondary` for meaningful text.
- Use `accent` for selected states, key links and primary branded actions.
- Use semantic success/warning/danger tokens for status meaning.
- Use focus and outline roles for visible control boundaries and keyboard focus.

Never infer that a colour is safe for text from its name. Check the actual foreground/background pairing and component state. Target WCAG AA: 4.5:1 for normal text, 3:1 for large text and meaningful non-text controls/indicators.

## 8. Neumorphism and elevation

Neumorphism is a surface treatment, not the layout system.

### Raised surfaces
- Use a subtle tonal step from the parent background.
- Use a single low-opacity ambient shadow with a faint highlight when appropriate.
- Reserve for floating actions, focused panels or a small number of meaningful grouped surfaces.
- Prefer flat tonal cards for repeated lists and dense content.

### Inset surfaces
- Use for controls whose interaction benefits from an inset affordance, such as a keypad well or a search/input area.
- Keep the inner contrast subtle but preserve a clear boundary and focus state.
- Do not put every text field or chip into an inset well.

### Dark-theme treatment
- Use dark shadows and very faint highlights.
- Do not use white glow, bright outlines or glossy gradients as a substitute for tonal hierarchy.
- Small tonal shifts between surface tokens should do most of the work.

### Hard limits
- One meaningful elevation level is the default.
- Avoid nested raised cards inside raised cards.
- Never use a shadow as the only clickable, selected, focus, error or disabled cue.
- Do not animate large shadow changes; pressed feedback should be fast and restrained.

Exact component recipes are in [`component-specifications.md`](./component-specifications.md).

## 9. Typography

Functional content uses a highly legible sans-serif. A restrained serif may be used for occasional editorial display, but it is optional and must not spread into compact controls.

| Style | Size / line height | Typical use |
|---|---|---|
| Display large | 36 / 44 | Rare hero or prominent number |
| Headline large | 30 / 38 | Screen-level title |
| Headline medium | 26 / 34 | Major section |
| Title large | 22 / 28 | Panel title |
| Title medium | 16 / 24 | Card or row title |
| Body large | 16 / 24 | Primary body text |
| Body medium | 14 / 20 | Secondary body text |
| Label large | 14 / 20 | Button and control label |
| Label medium | 12 / 16 | Metadata and compact label |

Values are sp/sp-equivalent and line heights are design targets. Follow native type scaling and typography APIs. Do not use ultra-light weights for small labels. Do not clip enlarged text.

## 10. Component grammar

Use existing native or app-specific components where possible, but map them to the shared component recipes.

- **Cards:** neutral, calm grouping; flat by default.
- **Buttons:** distinct primary, secondary and tertiary hierarchy; min 48dp touch target.
- **Icon buttons:** min 48dp touch target and accessible name when icon-only.
- **Inputs:** clear boundary, persistent label where needed, visible focus and error states.
- **Lists:** flat rows, aligned content and subtle dividers.
- **Navigation:** quiet inactive state and clear selected state.
- **Dialogs/sheets:** readable surface, clear action order and platform-consistent dismissal.
- **Notifications:** priority and content first; system-owned layout cannot be restyled freely.
- **Empty states:** concise explanation and next action; illustration optional.
- **Critical operational controls:** use domain conventions and unmistakable state feedback; do not force neumorphic treatment onto them.

See [`component-specifications.md`](./component-specifications.md).

## 11. Illustration and texture

The visual identity does not depend on illustration. When used, artwork must be subordinate to content and meaningful to the screen.

Acceptable placements include an intentional onboarding moment, a brand/home-screen hero or an empty state where it improves understanding. Keep backgrounds quiet, use theme-compatible tones and ensure decorative assets do not reduce contrast.

Avoid:
- artwork on every screen;
- artwork behind a dialpad, call controls, settings forms or notifications;
- repeating the same motif across cards;
- busy grain or gradients beneath text;
- decorative characters whose meaning is unknown;
- images that appear interactive but are not.

Decorative images must have empty accessibility descriptions when truly decorative. Meaningful images need an appropriate description.

## 12. Motion

Motion should make state changes easier to understand, not call attention to itself.

- Fast feedback: 120ms.
- Standard control transition: 180ms.
- Small panel transition: 240ms.
- Use the shared easing tokens.
- Prefer subtle fades, short movement and restrained state transitions.
- Avoid springy/bouncy motion as the default.
- Never delay an action to finish a decorative animation.
- Respect the platform's reduced-motion setting; remove nonessential movement.

## 13. Interaction states

Every interactive component must define the states relevant to its function:

| State | Requirement |
|---|---|
| Default | Clear affordance and readable content |
| Pressed | Immediate feedback; may use a subtle inset/tonal change |
| Focused | Visible outline/focus ring, not shadow alone |
| Selected | Persistent indicator in addition to colour or elevation |
| Disabled | Clearly unavailable but still legible |
| Loading | Explain or indicate progress; prevent accidental duplicate actions |
| Error | Identify the issue and recovery path |
| Success | Confirm completion without relying on colour alone |

Hover is optional on touch-first interfaces but should be defined for desktop/web where it aids discoverability.

## 14. Accessibility and usability

- Meet WCAG AA contrast as the default target.
- Check text, icons, outlines and focus indicators in both themes and all relevant states.
- Target 48dp minimum Android touch targets and 44 CSS px web targets where practical.
- Support keyboard use, visible focus, screen readers, semantic labels and logical reading order.
- Do not rely on hue, shadow, shape or motion alone to convey meaning.
- Support text enlargement and system font scaling.
- Respect reduced-motion and platform accessibility settings.
- Test error, warning, selected and disabled states in both themes.
- For critical actions, preserve conventional meaning and placement where users depend on recognition.

## 15. Cross-app consistency

Every app adopting this language should share:
- Washi and Moonlit Ink semantic token values;
- spacing, radii, type scale and motion;
- component states and surface grammar;
- restrained accent use;
- accessibility acceptance criteria.

Apps may have different information architecture, feature density and platform conventions. Do not force identical screen layouts across unrelated products.

## 16. Versioning and change control

The design language is versioned. Shared changes must update the canonical JSON and all maintained platform adapters. A visual change should include previews or screenshots for both themes. When an app deviates for platform or product reasons, document the reason locally rather than silently forking tokens.
