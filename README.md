# UI Rules — Quiet Neumorphism

A shared design-system specification for a family of personal applications.

**Quiet Neumorphism** combines a calm, paper-like visual identity with restrained tactile surfaces. Its visual references include Japanese-inspired ink-wash atmosphere, warm paper, plum-toned accents, charcoal and mist — but the identity is carried primarily by colour, composition, typography, spacing, surfaces and interaction. It is **not an illustration pack** and does not require cat, blossom or landscape artwork on app screens.

## Themes

- **Washi** — light theme: warm parchment, soft ivory surfaces, charcoal typography and a restrained plum accent.
- **Moonlit Ink** — dark theme: warm charcoal surfaces, moonlit text, faded blossom accents and deliberately controlled tonal depth.

Both themes are designed independently. Dark mode is not a colour inversion.

## Start here

1. Read [`AGENTS.md`](./AGENTS.md) before UI implementation or review.
2. Read [`docs/design-language.md`](./docs/design-language.md) for the design principles and global rules.
3. Read [`docs/color-system.md`](./docs/color-system.md) for semantic colour roles and Material 3 mappings.
4. Read [`docs/component-specifications.md`](./docs/component-specifications.md) before creating shared UI components.
5. Read the relevant platform adapter, for example [`docs/platform/android-compose.md`](./docs/platform/android-compose.md).
6. Use [`tokens/ui-tokens.json`](./tokens/ui-tokens.json) as the canonical platform-neutral token source.

## Repository map

| Path | Purpose |
|---|---|
| `AGENTS.md` | Cross-app instructions for coding agents |
| `docs/design-language.md` | Core visual identity and principles |
| `docs/color-system.md` | Semantic colour roles, theme values, contrast rules |
| `docs/component-specifications.md` | Component dimensions, surfaces and states |
| `docs/platform/android-compose.md` | Jetpack Compose / Material 3 implementation guidance |
| `docs/quality-checklist.md` | Review and release acceptance checklist |
| `tokens/ui-tokens.json` | Canonical, platform-neutral design tokens |
| `tokens/ui-tokens.css` | CSS custom-property adapter |
| `tokens/android/QuietNeumorphismTokens.kt` | Kotlin / Jetpack Compose reference adapter |

## Non-negotiable principles

- Use semantic tokens. Do not invent local palettes or one-off shadow systems.
- Implement Washi and Moonlit Ink as first-class themes.
- Use neumorphic depth sparingly; hierarchy and accessibility must not depend on shadows.
- Prefer calm composition, clear hierarchy, generous but purposeful whitespace and readable typography.
- Decorative artwork and texture are optional product decisions. They are never required by this design language and must not be repeated on every screen.
- Preserve platform conventions for system UI, permissions, notifications, calls, navigation and accessibility.
- Keep each platform implementation idiomatic while preserving the same semantic roles and visual intent.

## Source-of-truth policy

- `tokens/ui-tokens.json` is canonical for shared token values.
- CSS and Kotlin files are platform adapters. Keep them aligned with the JSON.
- The docs define intent, component behaviour and acceptance criteria.
- Individual apps may add product-specific components, but shared changes must be documented here before being adopted by multiple apps.

## Change process

For any shared token or pattern change, update the JSON and every affected adapter and document in the same pull request. Add before/after screenshots or previews when a visual change is involved. Explain any platform-specific deviation in the relevant app or adapter documentation.
