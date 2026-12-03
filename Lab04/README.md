# Lab 04 — Activities, Composables and State

Two independent Android Studio projects:

| Folder | What it is | Package |
|---|---|---|
| `Lab04Attendance/` | Guided Tasks 1–4: the Attendance card | `sa.edu.iau.cshj.lab04` |
| `StudyPlanner/` | Individual assignment — Semester App Part 1 | `sa.edu.iau.cshj.studyplanner` |

Both: Kotlin, Jetpack Compose, Material 3, Kotlin DSL, minimum SDK 26, one Activity (`MainActivity`) with `MAIN` + `LAUNCHER`.

## How to open
Android Studio → **File → Open** → choose `Lab04/Lab04Attendance` (or `Lab04/StudyPlanner`) → wait for Gradle sync → Run ▶.

## Lab04Attendance (Tasks 1–4)
- `ui/AttendanceScreen.kt`
  - `AttendanceUiState` — data class, all `val`, all with defaults (Task 2.4).
  - `AttendanceScreen` — stateless; TODO 1 shows `Checked in: ${uiState.checkedInCount}`; TODO 2 is `Button(onClick = onCheckIn, enabled = !uiState.isCheckedIn)` (Task 3.1).
  - Two previews: **Not checked in yet** and **Already checked in** (Tasks 3.2, 3.4).
  - `AttendanceRoute` owns the state with `remember { mutableStateOf(...) }` and makes a new state with `copy` (Task 4.1).
- `MainActivity.kt` calls `AttendanceRoute()` inside `setContent` (Task 4.2).

## StudyPlanner — Semester App Part 1
- `ui/PlannerHomeScreen.kt`
  - P1.3 `PlannerUiState(greeting, totalTasks, doneTasks)` — all `val`, all with defaults.
  - P1.4 `PlannerHomeScreen(uiState, onMarkDoneClick, modifier = Modifier)` — stateless; shows the greeting, a progress line (`3 of 7 done`) and one button.
  - P1.5 Two previews: **Nothing done yet** (0 of 7) and **Everything done** (7 of 7, button disabled).
  - P1.6 `PlannerHomeRoute` owns the state and produces a new state with `copy`; called from `setContent`.
- P1.7 Manifest: one Activity with `MAIN` + `LAUNCHER`, label `Study Planner`.

## Build and test results (3 Dec 2026)
- `./gradlew assembleDebug` — **BUILD SUCCESSFUL** for both projects.
- Run on emulator Pixel_10 (Android API 37):
  - Attendance: opened with `Checked in: 12`; tapped **Check in** once → `Checked in: 13` and the button became disabled.
  - Study Planner: opened with `0 of 7 done`; tapped the button 3 times → `3 of 7 done`.
- Screenshots in `screenshots/` (taken from the emulator with `adb screencap`):
  `attendance_01_before_tap.png`, `attendance_02_after_tap.png`, `planner_01_home_start.png`, `planner_02_after_button_tapped.png`.
- The previews compile but were **not** captured — Android Studio Design view screenshots must be taken by the student.

## Small deviations from the sheet
- `.safeDrawingPadding()` was added to each screen's `Column` modifier. Without it the title is drawn under the status bar because the template calls `enableEdgeToEdge()`.
- Library versions follow the Android Studio template already used in this repository (AGP 9.4.1, compileSdk/targetSdk 37, Compose BOM 2026.02.01).

## Still to do by the student (cannot be generated)
- [ ] Guided Tasks 1.1–1.4, 2.1–2.3, 3.5, 4.4, 4.6: written answers, done by hand during the session.
- [ ] Task 1.4 and Task 4.5 "break it on purpose" experiments — run them yourself, show the instructor, then undo them (Checkpoint 4).
- [ ] P1.1 paper sketch + state list — photograph it.
- [ ] Two screenshots of the Study Planner previews from Android Studio (Split/Design view).
- [ ] Review the AI Use & Disclosure Log (`AI_Use_Disclosure_Log.md`) and add what you changed afterwards.
