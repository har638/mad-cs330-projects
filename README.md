# MAD CS-330 / CS-330L — Assignments & Lab Manual 2

Complete Android Studio projects for:

- **Assignment #2 (CS-330)** — Part B: 5 lab tasks (`assignment_q1` … `assignment_q5`)
- **Lab Manual 2 (CS-330L)** — 8 labs (`lab01` … `lab08`)

All apps are **Kotlin**, use the default Android Studio project boilerplate
(Material3 theme, version catalog, Gradle Kotlin DSL) and each lives in its own
Gradle module so every task produces its own APK.

## Modules

| Module | Task | APK (after CI) |
|---|---|---|
| `assignment_q1` | Key-Value Sets — Theme & User Session Saver | `assignment_q1-debug.apk` |
| `assignment_q2` | Internal File Storage — Quick Notes Logger | `assignment_q2-debug.apk` |
| `assignment_q3` | SQLite — Student Record Manager | `assignment_q3-debug.apk` |
| `assignment_q4` | HTTPClient (Retrofit) — Live API Data Fetcher | `assignment_q4-debug.apk` |
| `assignment_q5` | App Widget + Notification Alert | `assignment_q5-debug.apk` |
| `lab01` | Dynamic Menus & XML Menu Resources | `lab01-debug.apk` |
| `lab02` | Services (SyncService) | `lab02-debug.apk` |
| `lab03` | Explicit & Implicit Intents | `lab03-debug.apk` |
| `lab04` | SharedPreferences settings screen | `lab04-debug.apk` |
| `lab05` | Internal Files + SQLite (Books) | `lab05-debug.apk` |
| `lab06` | HttpURLConnection + Coroutines | `lab06-debug.apk` |
| `lab07` | JSON Parsing (JSONObject / JSONArray) | `lab07-debug.apk` |
| `lab08` | QuickAlertWidget + Notifications | `lab08-debug.apk` |

## Building — GitHub Actions

This repo contains `.github/workflows/build-apks.yml`. Push it to an empty
GitHub repository:

```bash
git remote add origin git@github.com:<you>/<repo>.git
git push -u origin main
```

On every push, GitHub Actions checks out the code, sets up JDK 17, runs
`./gradlew assembleDebug` and uploads **all 13 debug APKs** as the
`all-apks` artifact (Actions → workflow run → Artifacts).

## Opening in Android Studio

File → Open → select this folder. Gradle sync downloads everything
(AGP 8.7.3, Gradle 8.9, Kotlin 2.0.21).

## Taking screenshots on a real phone

1. On the phone: Settings → About → tap *Build number* 7× to enable
   Developer options, then enable *USB debugging*.
2. Install any APK (`adb install assignment_q1-debug.apk` or copy the file
   to the phone and open it).
3. Take the required screenshots (UI, notification shade, widget on the
   home screen, etc.). For *Device File Explorer* / *Logcat* /
   *Database Inspector* shots, keep the phone connected over USB while the
   project is open in Android Studio.

## Toolchain

- Gradle 8.9 (wrapper) · AGP 8.7.3 · Kotlin 2.0.21 · JDK 17
- compileSdk 35 · minSdk 24 · targetSdk 34
- `Theme.Material3.DayNight` (default theme style)
