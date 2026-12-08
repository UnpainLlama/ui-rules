# UI Rules — Quiet Neumorphism

A shared, implementation-oriented design language for the personal apps in this workspace.

The visual direction combines **restrained neumorphism** with the calm, atmospheric qualities of the supplied Japanese-inspired ink-wash reference: warm paper, plum-blossom accents, charcoal branches, soft reflections, delicate organic details and generous negative space.

## Theme names

- **Washi** — the light theme: warm parchment, ivory surfaces, charcoal typography and muted plum accents.
- **Moonlit Ink** — the dark theme: warm charcoal, moonlit text, faded blossom accents and low-contrast atmospheric depth.

Both themes are expressions of the same design system. Dark mode is not a simple inversion of light mode.

## Start here (agents and contributors)

1. Read [`AGENTS.md`](./AGENTS.md) before implementing or reviewing UI.
2. Read [`docs/design-language.md`](./docs/design-language.md) for the full visual, interaction and accessibility rules.
3. Use [`tokens/ui-tokens.json`](./tokens/ui-tokens.json) as the canonical token source.
4. Use [`tokens/ui-tokens.css`](./tokens/ui-tokens.css) as the CSS custom-property reference. Keep it in sync with the JSON tokens.

## Repository map

| Path | Purpose |
|---|---|
| `AGENTS.md` | Instructions for coding agents working across all apps |
| `docs/design-language.md` | Canonical design specification and component guidance |
| `tokens/ui-tokens.json` | Platform-neutral semantic design tokens |
| `tokens/ui-tokens.css` | CSS custom properties for web implementations |

## Non-negotiable principles

- Build every screen in both Washi and Moonlit Ink.
- Prefer semantic tokens over hard-coded colours, radii, spacing or shadows.
- Use neumorphism sparingly; hierarchy and accessibility must not depend on shadows alone.
- Keep illustration and texture as atmospheric accents, never as obstacles to reading or interaction.
- Preserve generous whitespace, calm composition and clear navigation.
- Meet accessibility requirements, including contrast, focus visibility, touch targets and reduced-motion preferences.

## Change process

When changing the shared visual language, update the design guide and both token files in the same change. Explain any intentional platform-specific deviation in the app that needs it. Do not silently introduce a third palette, a new shadow vocabulary or one-off component styling.

This repository is the cross-app source of truth. Individual apps may add product-specific patterns, but they should extend these rules rather than fork the visual identity.
