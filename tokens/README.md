# Token files and adapters

- `ui-tokens.json` is the canonical platform-neutral token source.
- `ui-tokens.css` is the CSS adapter.
- `android/QuietNeumorphismTokens.kt` is the Jetpack Compose adapter/reference implementation.

The adapters are currently maintained alongside the JSON; they are **not generated automatically**. Any token change must update all affected adapters in the same pull request. Reviewers should compare semantic role values, component dimensions, typography, radii, spacing, motion and elevation before merging.

Do not edit only one adapter and assume the other platforms will inherit the change.
