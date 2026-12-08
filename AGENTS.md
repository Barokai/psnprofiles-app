# AGENTS.md — psnprofiles-app

Fan-made Kotlin/Compose Multiplatform app that browses PSNProfiles trophy guides by parsing the website's HTML (no official API). Public repo, Apache-2.0. See `README.md` and `CONTRIBUTING.md` for the user-facing side; `docs/PLAN.md` holds planning notes.

## Layout
- `shared/`: KMP module (`commonMain`, `androidMain`, `iosMain`): parsing (`GuideRepository`), networking (Ktor), screens (Voyager) and the `NativeHtmlRenderer` HTML-to-Compose table/text engine. Most changes go here.
- `androidApp/`: Android entry point, resources, `debug.keystore`.
- `iosApp/`: Xcode project (only `project.pbxproj` is tracked).
- Versions live in `gradle/libs.versions.toml` and updated by Renovate (monthly, grouped).

## Commands
- `./gradlew :androidApp:assembleDebug`: build the debug APK (what CI runs).
- `./gradlew installDebug`: install on a device/emulator.
- `./gradlew clean` / `cleanup.sh`: clean build output and IDE state (the script deletes `.idea`, `.gradle`, `build`, iOS Pods).
- There is no test suite and no lint task; the CI build is the check. Run `:androidApp:assembleDebug` before pushing.
- Requires JDK 17.

## Rules and gotchas
- **Never commit `org.gradle.java.home`** (or other machine-specific paths) to `gradle.properties`; put it in `~/.gradle/gradle.properties`.
- **`androidApp/debug.keystore` and the `signing.*` values in `gradle.properties` are committed on purpose** (standard debug credentials) so sideloaded and CI builds update each other. Don't replace or "fix" them.
- Don't store or redistribute PSNProfiles content in the repo. The locally saved pages (`guide.html`, `game.html`, `brotato.html` and their `*_files/`) are gitignored test fixtures: keep them out of commits.
- Only debug APKs are built; there is no release signing or Play Store distribution.
- CI: `.github/workflows/android_build.yml` builds on push/PR to `main`; releases only via manual `workflow_dispatch` with "Create Release" and a version.
- Keep it iOS-compatible: shared code goes in `commonMain` with `expect/actual` in `androidMain`/`iosMain`.
- When behavior, build steps or CI change, update `README.md` (build/CI/architecture sections) and `CONTRIBUTING.md` in the same PR.

## Git
Branch per change, PR to `main`, squash-merge. Conventional commit style (`feat:`, `fix:`, `chore:`, `docs:`).
