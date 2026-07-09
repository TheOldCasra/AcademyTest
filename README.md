# AcademyTest — Android port

A Kotlin + Jetpack Compose rebuild of the iOS app in `AcademyTest/` (SwiftUI), built as a
Challenge-Based Learning exercise: take an app you didn't design, and rebuild it as a genuinely
native experience on a second platform — not a reskin, but something that follows that platform's
own conventions as faithfully as the original followed iOS's.

## CBL log

**Big idea.** Cross-platform product thinking: the same functionality, expressed idiomatically on
two different platforms with two different design systems.

**Essential question.** What does it actually take to take an iOS/SwiftUI app and rebuild it as a
native Android app — matching its behavior exactly, while following Android's own architecture
conventions and Material Design instead of just visually copying iOS?

**Challenge.** Port `AcademyTest` to Android using Kotlin + Jetpack Compose: same features, same
data, same interactions, built against Material Design 3 (Android's equivalent of Apple's Human
Interface Guidelines), with the process documented openly — including AI tool use — through commit
history, code comments, and this file.

**Guiding questions.**
- What replaces Xcode, CocoaPods/SPM, and the simulator on Android?
- What's the Android equivalent of SwiftUI + the Observation framework (`@Observable`)?
- What's Android's HIG? How opinionated is it, and how do I apply it deliberately rather than
  cosmetically?
- How do `NavigationSplitView`, `.sheet`, `Form`/`Section`, and `List`/`.onDelete` map onto Compose?
- Where should state live, and which direction should data flow?
- What can I actually verify inside an AI sandbox with no Android SDK/emulator, and what has to be
  left for a real build?

**Guiding activities.**
1. Read every file in the iOS source end to end before writing a line of Android code.
2. Mapped each iOS file to an Android equivalent (table below) and decided, file by file, what's a
   direct translation vs. what needs a genuinely different idiom.
3. Scaffolded the Gradle/Compose project, then built up in the same order a real Android app would:
   data model → view models → reusable components → screens → navigation → theme → resources.
4. Committed after every layer with a message explaining *what* changed and *why*, so the commit
   history itself is a readable log of the process.

**Guiding resources.** The iOS source (ground truth for behavior); Android/Jetpack architecture
conventions (`ViewModel` + `StateFlow`, unidirectional data flow, Navigation-Compose, Material 3);
the Material Design 3 guidelines at `m3.material.io`; Claude (Anthropic), used throughout as
described below.

**Solution.** See "What was built" and the architecture table below.

**Reflection.** See "Honest gaps and next steps" at the bottom — what I'd still do with more time,
and what I deliberately chose not to attempt inside an environment I couldn't compile-check.

## AI tool use — disclosed

This port was built with Claude (Anthropic), inside Cowork, as a pair-programming session:

- **I directed it**: which repo, which tech stack (Compose vs. Views), how to prioritize scope
  under a same-day deadline, how to handle repo access, and I reviewed each step as it happened.
- **Claude wrote the code**: every Kotlin/XML/Gradle file, the color palette, and this README, one
  architectural layer at a time, translating the iOS source file-by-file.
- **Constraint that shaped the output**: the sandbox Claude ran in has no Android SDK, emulator, or
  Gradle/Maven network access (outbound network is allow-listed and blocks `services.gradle.org`,
  `maven.google.com`, and `raw.githubusercontent.com`), so nothing here was compiled or run during
  the session. Code was written for correctness as carefully as possible (consistent imports,
  brace/paren-balance checks, a full grep-based audit that every `R.string.*` reference has a
  matching resource), but **a real build in Android Studio is the actual first compile** — see
  "How to build and run."
- Every commit message in this repo follows the same disclosure pattern, so the process is visible
  without having to trust this paragraph in isolation.

## What was built

Full feature parity with the iOS source, not a partial/MVP cut:

- Item list, sorted alphabetically (case-insensitive) with creation order as a tie-breaker
- Add item via a bottom sheet, Save disabled until the trimmed name is non-empty, auto-focused
  text field, Done key saves
- Item detail: read-only name, favorite toggle, destructive delete
- Swipe-to-delete from the list, delete from the detail screen
- Favoriting stays in sync between list and detail (single source of truth in the view model)
- Empty state with an icon, message, and a call-to-action button
- Same seed data as the source (Lupo 🐺 favorited, Giraffa 🦒, Leone 🦁)
- Material 3 theme with Material You dynamic color on Android 12+, light/dark support
- Italian strings ported verbatim from the source, plus an English alternate (bonus — see below)

## Architecture notes (iOS → Android mapping)

| iOS source | Android equivalent | What changed and why |
|---|---|---|
| `AcademyTestApp.swift` | `MainActivity.kt` | `@main App` + `WindowGroup` collapse into one `ComponentActivity` calling `setContent`. |
| `Views/ContentView.swift` | `ui/navigation/AcademyTestNavHost.kt` | `NavigationSplitView` (adaptive two-pane) → `NavHost` with two routes (`items`, `items/{itemId}`). A true adaptive two-pane layout is possible with Material 3's `ListDetailPaneScaffold`, but that API is newer and I couldn't compile-check it here — documented as a next step rather than shipped un-verified. See "Honest gaps" below. |
| `ViewModels/ItemViewModel.swift` | `data/Item.kt` | `@Observable final class` (reference type, shared identity) → immutable `data class` (value type). Compose expects unidirectional data flow: one source of truth, immutable snapshots flowing down, events flowing up — not shared mutable objects. |
| `ViewModels/ItemsListViewModel.swift` | `ui/list/ItemsListViewModel.kt` | `@Observable` class with a plain `[ItemViewModel]` → `androidx.lifecycle.ViewModel` exposing `StateFlow<List<Item>>`. Mutations replace the list rather than mutating elements in place. |
| `ViewModels/AddItemViewModel.swift` | `ui/additem/AddItemViewModel.kt` | Small `@Observable` owned locally by the view → plain Kotlin class holding Compose `mutableStateOf`, created fresh per sheet open with `remember { }` — same lightweight, non-persistent lifetime as the source. |
| `Views/ItemsListView.swift` | `ui/list/ItemsListScreen.kt` | `List` + `.onDelete` → `LazyColumn` + Material 3 `SwipeToDismissBox`. `ContentUnavailableView` → a plain composable empty state. |
| `Views/AddItemView.swift` | `ui/additem/AddItemSheet.kt` | `.sheet` + `.presentationDetents([.medium])` → `ModalBottomSheet`. Toolbar Cancel/Save → a header row inside the sheet. |
| `Views/ItemDetailView.swift` | `ui/detail/ItemDetailScreen.kt` | `Form`/`Section`/`LabeledContent` → `Column`/`Row`/`HorizontalDivider`. Added an explicit back arrow, since `NavigationSplitView` drew one for free and a Compose back-stack doesn't. |
| `Views/ItemRowView.swift` | `ui/components/ItemRow.kt` | `HStack`/`VStack`/`Spacer` → `Row`/`Column` with a `weight(1f)` column doing the spacer's job. |
| `Views/FavoriteButton.swift` | `ui/components/FavoriteButton.kt` | Two-way `@Binding<Bool>` → one-way `(isFavorite, onToggle)` pair. SF Symbol `star`/`star.fill` → Material icon `StarBorder`/`Star`. |
| System styling / HIG | `ui/theme/{Color,Theme,Type}.kt` | This is the actual "Android HIG": Material Design 3, applied through `MaterialTheme`, a hand-authored teal tonal palette, and Material You dynamic color on API 31+. |

## What's deliberately different, and why

- **No true adaptive split view.** Documented above — `ListDetailPaneScaffold` is the honest
  equivalent of `NavigationSplitView`, left as a next step rather than shipped unverified.
- **No persistence.** The iOS source is in-memory only (data resets on relaunch); the Android port
  matches that intentionally rather than adding scope the source didn't have. Room/DataStore would
  be the natural next step if persistence became a requirement.
- **Strings live in `strings.xml`, not hardcoded.** The iOS source hardcodes Italian text directly
  in the Swift views. Porting those strings into Android string resources (rather than hardcoding
  them again in Kotlin) is standard Android practice and is what made adding the English
  alternate (`values-en/strings.xml`) essentially free.
- **Material You dynamic color.** Has no iOS equivalent — on Android 12+ the app can adopt the
  user's wallpaper-based color scheme automatically, which is arguably the most "natively Android"
  design decision in this port.

## Honest gaps and next steps

- **Not yet compiled.** Built in a sandbox with no Android SDK/emulator and a restrictive network
  allowlist — first real build happens in your Android Studio. I checked import consistency,
  brace/paren balance, and a full audit of every string resource reference by hand, but that is not
  a substitute for an actual `./gradlew build`.
- **Gradle wrapper jar is missing.** `gradle/wrapper/gradle-wrapper.properties` is correctly
  configured (Gradle 8.9), but `gradle-wrapper.jar` itself is a binary the sandbox couldn't fetch
  (see "Known gap" below) — Android Studio will offer to regenerate it on first open.
- **Adaptive list-detail layout** for tablets/foldables (see architecture table) — next step, not
  done.
- **No automated tests yet.** Given a same-day deadline, effort went into the app itself; unit
  tests for `ItemsListViewModel` (sort order, add/delete/toggle) would be the natural first test to
  add.

## Tools you'll need

- **Android Studio** (the one essential install — bundles the JDK, Android SDK, emulator, and
  Compose tooling). Get it from developer.android.com/studio.
- **A way to run the app**: either the Android Emulator (bundled with Android Studio, no extra
  hardware needed) or a physical Android phone with USB debugging enabled (Settings → About phone →
  tap "Build number" 7 times → Developer options → USB debugging).
- **Git** — you already have this if you're reading this file from a clone.
- For design reference, not installs: [Material Design 3](https://m3.material.io) (the guidelines
  this was built against, and Android's real equivalent of the HIG) and the
  [Material Theme Builder](https://m3.material.io/theme-builder) if you want to generate a
  different color palette from a seed color.

## Known gap: Gradle wrapper jar

The sandbox this was built in only has network access to a short allow-list of domains and could
not reach `services.gradle.org`, `maven.google.com`/`dl.google.com`, or
`raw.githubusercontent.com` — so `gradle/wrapper/gradle-wrapper.jar` (a small binary) couldn't be
fetched. `gradle-wrapper.properties` is correctly in place, pointing at Gradle 8.9. When you open
this project, Android Studio will detect the incomplete wrapper and offer to fix it automatically;
if it doesn't, use **File → Sync Project with Gradle Files**, or run `gradle wrapper` once from a
terminal if you have Gradle installed some other way (e.g. `brew install gradle` on macOS). This is
a one-time, well-understood fix, not a problem with the app itself.

## How to build and run

1. Open Android Studio → **Open** → select this `android/` folder.
2. Let Gradle sync (see "Known gap" above if it complains about the wrapper).
3. Press **Run ▶** with an emulator or a connected device on API 26 (Android 8.0) or newer.

## Project structure

```
app/src/main/java/it/beatcode/academytest/
├── MainActivity.kt
├── data/
│   └── Item.kt
├── ui/
│   ├── additem/      AddItemSheet.kt, AddItemViewModel.kt
│   ├── components/   FavoriteButton.kt, ItemRow.kt
│   ├── detail/        ItemDetailScreen.kt
│   ├── list/          ItemsListScreen.kt, ItemsListViewModel.kt
│   ├── navigation/    AcademyTestNavHost.kt
│   └── theme/         Color.kt, Theme.kt, Type.kt
└── res/
    ├── values(-en)/strings.xml
    ├── values/colors.xml, themes.xml
    ├── drawable/ic_launcher_foreground.xml
    └── mipmap-anydpi-v26/ic_launcher(_round).xml
```

See `git log` for the full incremental build history — one commit per layer above, each with a
message explaining what was ported and what, if anything, changed in translation.
