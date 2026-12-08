# Instructions for coding agents

These instructions apply to every agent, contributor and automated coding workflow using this repository or implementing one of its apps.

## Required reading

Before creating, changing or reviewing any user interface:

1. Read `docs/design-language.md`.
2. Read `tokens/ui-tokens.json`.
3. For CSS-based apps, read and use `tokens/ui-tokens.css`.

Do not rely on a verbal description, an old screenshot or a previous implementation when the current rules are available here.

## Source of truth

- `tokens/ui-tokens.json` is the canonical, platform-neutral token source.
- `tokens/ui-tokens.css` is the CSS custom-property representation. Keep values aligned with the JSON.
- `docs/design-language.md` defines visual intent, component behaviour and accessibility requirements.
- If a requirement is missing, choose the simplest option consistent with the design language and document the decision. Do not create a competing design system.

## Mandatory implementation rules

1. Implement both **Washi** (light) and **Moonlit Ink** (dark) themes. Do not implement dark mode as a blind colour inversion.
2. Use semantic theme tokens. Avoid hard-coded palette values in components.
3. Keep neumorphic depth subtle. Do not use shadows as the only indication of boundaries, selection, clickability or focus.
4. Preserve a calm hierarchy: generous spacing, clear grouping, restrained accents and readable typography.
5. Use illustrations, botanical motifs, paper grain and atmospheric gradients sparingly. Never place decorative detail behind important text or controls.
6. Provide complete interaction states: default, hover (where relevant), pressed, focused, disabled, loading, selected, error and success as applicable.
7. Respect platform conventions for navigation, system bars, permissions, notifications and dialogs. The visual identity should shape the surface, not break expected behaviour.
8. Check contrast, text scaling, keyboard/focus access, touch target size and reduced-motion behaviour.
9. Keep controls visually consistent across apps. Extend an existing pattern before inventing a new one.
10. Do not introduce new colours, typography families, shadow styles, radii or motion curves without updating this repository.

## Component implementation guidance

- **Cards and panels:** use the theme surface tokens; reserve raised neumorphic treatment for meaningful grouping.
- **Primary actions:** use the semantic primary accent with clear text and a visible pressed/focus state. Do not make every action a plum-filled button.
- **Inputs:** communicate borders, focus, error and disabled state independently of shadow.
- **Navigation:** keep labels and active state clear; use the accent sparingly.
- **Dialogs and sheets:** maintain strong reading contrast and a clear action hierarchy; avoid over-decoration.
- **Notifications and status surfaces:** prioritise fast scanning, clear priority and platform-native expectations.
- **Empty states:** a small ink-wash illustration may add atmosphere, but the next action and explanatory text remain primary.

## Before marking UI work complete

- [ ] Both themes are implemented and checked.
- [ ] Components consume semantic tokens rather than local hard-coded styling.
- [ ] Text and interactive elements meet contrast requirements.
- [ ] Focus, pressed, disabled and error states are visible.
- [ ] Layout remains usable at narrow widths and with enlarged text.
- [ ] Decorative art does not obscure content or controls.
- [ ] Motion respects reduced-motion settings.
- [ ] Platform-native behaviours remain intact.
- [ ] Any new shared pattern or token is documented here.

If an app has a legitimate platform constraint that prevents exact reuse, preserve the intent and accessibility, then document the adaptation. Do not silently diverge.
