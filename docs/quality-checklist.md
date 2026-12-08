# UI Quality Checklist — Quiet Neumorphism

Use this checklist for implementation reviews and release readiness.

## Design-system consistency
- [ ] Washi and Moonlit Ink are complete themes, not inversions.
- [ ] UI uses semantic tokens from the canonical source.
- [ ] Platform adapters match `tokens/ui-tokens.json`.
- [ ] No unexplained one-off colours, radii, shadow recipes or motion curves were introduced.
- [ ] Flat surfaces remain the default for repeated data.
- [ ] Neumorphic elevation is limited and meaningful.
- [ ] Decorative imagery is optional and does not appear merely to satisfy the reference aesthetic.

## Component states
- [ ] Default state is clear.
- [ ] Pressed state provides immediate feedback.
- [ ] Keyboard/accessibility focus is visible without relying on shadow.
- [ ] Selected state remains clear when colour is unavailable.
- [ ] Disabled state remains understandable.
- [ ] Loading prevents accidental repeated actions.
- [ ] Error state includes a useful recovery path.
- [ ] Success state communicates completion.

## Accessibility
- [ ] Normal text contrast is at least 4.5:1.
- [ ] Large text contrast is at least 3:1.
- [ ] Meaningful non-text controls and indicators target at least 3:1.
- [ ] Text scaling does not clip content.
- [ ] Touch targets meet platform guidance.
- [ ] Icon-only actions have accessible names.
- [ ] Reading order and keyboard navigation are logical.
- [ ] Reduced motion is respected.
- [ ] Colour is never the only state signal.

## Responsive and content quality
- [ ] Narrow screen, large screen and orientation changes are handled where relevant.
- [ ] Long names, numbers, labels and translated strings do not break the layout.
- [ ] Keyboard and system insets are handled.
- [ ] Empty, loading and error states are designed.
- [ ] Content density suits the task instead of being forced into card layouts.

## Platform integration
- [ ] Target app's `AGENTS.md` and conventions are followed.
- [ ] Navigation, permissions and system bars retain platform behaviour.
- [ ] Notifications and OS-owned UI are not represented as fully controllable.
- [ ] Critical actions preserve established recognition and interaction semantics.
- [ ] Unit/UI tests and device/emulator checks are run where applicable.

## Evidence for review
- [ ] Attach one Washi preview/screenshot for the affected flow.
- [ ] Attach one Moonlit Ink preview/screenshot for the affected flow.
- [ ] Include relevant states, not only the default screen.
- [ ] Record known platform-specific deviations.
