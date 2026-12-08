# Android Compose Adapter — Quiet Neumorphism

This guide maps the shared design language to native Android using Kotlin, Jetpack Compose and Material 3. It is an adapter, not a new application architecture.

## 1. Read the host project first

Before implementation, inspect the target application's:
- `AGENTS.md` and contribution rules;
- existing theme entry point and design-system/shared UI module;
- icon abstraction;
- typography, shape and spacing conventions;
- theme preference persistence;
- activity and window-inset handling;
- notification and system integration.

Do not create a parallel design system if the app already has a suitable shared module.

## 2. Token mapping

Use `tokens/ui-tokens.json` as the canonical source. The Kotlin reference adapter is `tokens/android/QuietNeumorphismTokens.kt`.

Map:
- semantic colours to `MaterialTheme.colorScheme`;
- typography tokens to `MaterialTheme.typography`;
- radii to `MaterialTheme.shapes`;
- spacing/elevation/motion values to named Compose constants or a project-owned token object.

Avoid raw `Color(0x...)`, arbitrary `dp`, `sp` and shadow values in feature screens. Exceptions such as platform-required dimensions or call-control geometry should be named and documented.

## 3. Material 3

- Use the explicit Washi `lightColorScheme` and Moonlit Ink `darkColorScheme` values.
- Map all roles used by Material 3, not only primary/background/surface.
- Set wallpaper dynamic colour off by default for a branded application.
- Keep system light/dark preference as one option, alongside explicit light and dark options where the product supports them.
- Do not change the user's saved theme preference while implementing the visual redesign.
- Verify Material defaults for filled/tonal buttons, text fields, chips, navigation bars, cards and dialogs; override only where the design specification calls for it.

The token adapter includes reference colour schemes and shape values. Apps may add contrast-specific variants, but those must preserve the same semantic intent and be tested.

## 4. Compose theme shape

A typical integration looks like:

```kotlin
@Composable
fun ProductTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) QuietMoonlitInkColorScheme else QuietWashiColorScheme,
        typography = QuietTypography,
        shapes = QuietShapes,
        content = content
    )
}
```

This is a pattern, not a directive to rename or replace an existing theme function. Integrate the scheme into the application's existing provider and preference flow.

## 5. Surface and component implementation

- Prefer Material 3 `Surface`, `Card`, `Button`, `OutlinedButton`, `TextField`, `NavigationBar`, `AlertDialog` and `ModalBottomSheet` where they satisfy interaction requirements.
- Wrap recurring project-specific treatments in shared composables, not duplicated per-feature modifiers.
- Use tonal elevation and carefully controlled shadows. Material elevation is not the same as a two-sided neumorphic highlight/shadow; do not stack large custom effects onto Material defaults.
- If an inner-shadow effect is difficult to implement reliably, use a flat tonal surface instead of a brittle custom draw implementation.
- Keep ripple/indication and semantics intact.
- Use `minimumInteractiveComponentSize()` or an equivalent layout/semantics approach so small visual icons still have adequate hit targets.
- Use `WindowInsets`, `statusBarsPadding()`, `navigationBarsPadding()` and keyboard insets deliberately.

## 6. Typography

- Use Compose's `Typography` roles and platform font scaling.
- Use a system sans-serif for functional UI.
- A serif display face is optional for editorial content only.
- Do not bundle a new font solely to imitate the reference image.
- Avoid hard-coded font sizes in feature screens when a Material typography role is suitable.
- Use `sp`, not `dp`, for text.

## 7. Icons and strings

If the target app has a central icon system, use it. Do not insert ad hoc icon libraries or call Material `Icon` directly when project conventions require a wrapper.

Use Android string resources and `stringResource` in composables. Support plural resources correctly. Do not hard-code visible strings in Kotlin UI.

## 8. Theme preferences and dynamic colour

Keep theme selection in the application's existing settings mechanism. Typical choices are:
- always light (Washi);
- always dark (Moonlit Ink);
- follow system.

Do not invent a second persistence mechanism. If a preference already exists, preserve its key and migration behaviour.

Dynamic colour should be disabled by default when it would override the brand scheme. If the app offers dynamic colour as an explicit separate option, make the choice visible, persist it, and test contrast for every generated scheme.

## 9. Android platform surfaces

The app does not fully control all Android UI.

### In-call activity and lock screen
- Preserve call lifecycle, answer/decline, hold, audio routing, DTMF and conference behaviour.
- Keep critical call actions immediately recognisable and high contrast.
- Preserve `showWhenLocked`, `turnScreenOn`, edge-to-edge and window behaviour as required by the host app.
- Verify the theme provider is applied when the in-call activity renders independently of the main activity.

### Notifications
- The system owns notification templates, much of their appearance, shade layout, system icons and some action presentation.
- App-controlled content includes channel name/description, title/text, person/avatar data, large icon, action labels and accent hints where the platform permits.
- Do not promise pixel-perfect themed notification shade cards.
- Preserve channel IDs, importance, sound/vibration and full-screen-intent behaviour unless the task explicitly concerns notification behaviour and has been separately reviewed.

### System bars
- Coordinate status/navigation bar icon brightness with the active theme and edge-to-edge content.
- Respect cutouts, gesture navigation, contrast enforcement and OS-specific behaviour.
- Do not hard-code a system-bar colour that breaks with a system theme or activity transition.

## 10. OpenDialer reference integration

The public `oxcened/opendialer` project is a concrete example of an existing Compose app to which this design language can be adapted. The following paths were inspected on its `main` branch during preparation of this guide; verify current code before implementation because upstream may change.

| Existing location | Recommended responsibility |
|---|---|
| `core/common/.../ui/Theme.kt` | Map the Washi/Moonlit Material 3 schemes, typography and shapes |
| `core/common/.../ui/Colors.kt` | Replace/adapt generated palette values with the canonical scheme |
| `core/common/.../ui/AppProviders.kt` | Preserve existing theme preference observation and provider composition |
| `core/common/.../ui/AppThemeExtension.kt` | Retain extension points; do not make global artwork mandatory |
| `core/common/.../ui/AppIcons.kt` | Continue centralising icons through `AppIcons` / `AppIcon` |
| `core/common/CustomColors.kt` | Map non-Material semantic roles such as success where necessary |
| `feature/appShell/.../HomeScreen.kt` | Apply shared surfaces, navigation, search and spacing |
| `feature/calls/.../CallsScreen.kt` | Apply list, avatar, filter and status patterns |
| `core/common/.../Dialpad.kt` | Apply keypad surface and pressed-state pattern |
| `feature/inCall/.../InCallScreen.kt` | Apply the separate critical-control specifications |
| `feature/inCall/.../InCallActivity.kt` | Preserve independent activity and lock-screen lifecycle |
| `feature/inCall/.../service/CallNotificationManager.kt` | Style only app-controlled notification content; preserve Telecom behaviour |
| `feature/settings/.../DisplayOptionsScreen.kt` | Preserve existing Light/Dark/System choice and update visual presentation |

OpenDialer-specific constraints discovered in its own `AGENTS.md` include:
- visible strings use Android resources and Compose `stringResource`;
- icons are added to `AppIcons` and displayed using `AppIcon`;
- new libraries go through the Gradle version catalog;
- screen files remain focused on composition/event wiring;
- changes are made through focused pull requests using Conventional Commits.

These are host-project rules, not universal rules for every app. Always read the target project's own instructions.

## 11. Preview and test matrix

For each shared component, provide previews for:
- Washi;
- Moonlit Ink;
- pressed/selected/disabled where relevant;
- narrow screen or compact width;
- large text or longer translated strings where relevant.

For calling flows, additionally verify:
- incoming call;
- outgoing/connecting;
- active call;
- held call;
- secondary call/conference;
- disabled controls during disconnecting/disconnected states;
- notification and lock-screen entry points.

Do not treat a Compose preview as a substitute for an emulator/device test of Telecom, notification, permission and system-window behaviour.

## 12. Dependencies

Do not add a dependency just to implement a surface, shadow or animation. Prefer the Compose/Material 3 capabilities already in the project. When a new dependency is genuinely required, follow the host project's version-catalog and review rules.
