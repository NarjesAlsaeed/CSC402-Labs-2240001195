# Lab 05 — Intents and Navigation

Two independent Android Studio projects:

| Folder | What it is | Package |
|---|---|---|
| `Lab05Courses/` | Guided Tasks 1–4: the Course Browser | `sa.edu.iau.cshj.lab05` |
| `StudyPlanner/` | Individual assignment — Semester App Part 2 (built on a copy of Lab04 Part 1) | `sa.edu.iau.cshj.studyplanner` |

Both: Kotlin, Compose, Material 3, minSdk 26, one Activity, Navigation Compose `2.10.2`, Kotlin serialization plugin `2.2.10` (same as `kotlin` in `gradle/libs.versions.toml`).

## How to open
Android Studio → **File → Open** → choose `Lab05/Lab05Courses` (or `Lab05/StudyPlanner`) → Gradle sync → Run ▶.
The emulator must have Google apps (browser and Phone).

## Lab05Courses
- `ui/CourseScreens.kt` — starter file from Appendix C, plus:
  - `HomeRoute` — website (`ACTION_VIEW`, `https://www.iau.edu.sa`) and TODO 1 dialer (`ACTION_DIAL`, `tel:0138000000`), both in `try`/`catch (ActivityNotFoundException)` with a Toast.
  - `CourseDetailRoute` — Share with `ACTION_SEND`, `text/plain`, `Intent.createChooser(send, "Share via")` (Task 4.1).
- `navigation/Routes.kt` — `@Serializable object Home`, `object CourseList`, `data class CourseDetail(val code: String)`.
- `navigation/CourseApp.kt` — `NavHost`; TODO 1 `navigate(CourseDetail(code))`; TODO 2 `backStackEntry.toRoute()`; TODO 3 `detail.code`; Back = `popBackStack()`.
- `MainActivity.kt` calls `CourseApp()`.

## StudyPlanner — Semester App Part 2
- P2.2 Navigation Compose + serialization plugin added to `app/build.gradle.kts`.
- P2.3 `navigation/Routes.kt`: `@Serializable object PlannerHome`, `@Serializable data class TaskDetail(val title: String)`.
- P2.4 `PlannerUiState.tasks: List<String> = emptyList()`; the Route starts with 3 tasks; each task is a button; new event `onTaskClick: (String) -> Unit`.
- P2.5 `ui/TaskDetailScreen.kt`: `TaskDetailUiState`, stateless `TaskDetailScreen(uiState, onShareClick, onBackClick, modifier)`, two previews (`Lab 5 report`, `Read Chapter 4`).
- P2.6 `TaskDetailRoute(title, onBackClick)` builds the share Intent: `Today I'm studying: <title>`.
- P2.7 `navigation/StudyPlannerApp.kt`: NavHost, start `PlannerHome`, `navigate(TaskDetail(title))`, `toRoute()`, `popBackStack()`; called from `setContent`.
- No screen composable receives a `NavController`; every Intent is built in a Route.

## Build and test results (3 Dec 2026)
- `./gradlew assembleDebug` — **BUILD SUCCESSFUL** for both projects.
- Emulator Pixel_10 (API 37):
  - Courses: **University website** opened Chrome; **Call the department** opened the Phone app (Google Dialer); Browse courses → CSC 231 showed `CSC 231`; device Back twice → Course list, then Home; CSC 402 → Share opened the share sheet with `I'm taking CSC 402 this semester!` (Quick Share, Chrome, Drive, Messages, Bluetooth listed); on-screen Back returned to Courses.
  - Study Planner: Home lists 3 tasks; tapping `Read Chapter 4` opened the detail screen with that title; Share opened the sheet with `Today I'm studying: Read Chapter 4`; on-screen Back and device Back both returned Home.
- Screenshots in `screenshots/` (emulator, `adb screencap`): `courses_01_home.png` … `courses_06_share_sheet.png`, `planner_01_home.png`, `planner_02_task_detail.png`, `planner_03_share_sheet.png`.
- Not tested by me: step 1.5 (`csc402://home` Toast), step 1.6 (removing try/catch), step 4.4 (removing `@Serializable`) — these are in-session experiments for you.

## Small deviations
- `.safeDrawingPadding()` added to each screen's `Column` (edge-to-edge template).
- The Study Planner home keeps the Part 1 "Mark one task done" button; `totalTasks` is set to 3 to match the 3 starting tasks.

## Still to do by the student
- [ ] Written answers for Tasks 1.1, 1.4, 1.5, 1.6, 2.1–2.3, 3.3–3.5, 4.2, the back-stack table 4.3, and 4.4.
- [ ] Break-on-purpose experiments 1.5, 1.6, 4.4 (show the instructor, then undo).
- [ ] P2.1 paper sketch of the detail screen + navigation map — photograph it.
- [ ] Screenshots of the two `TaskDetailScreen` previews from Android Studio.
- [ ] Review `AI_Use_Disclosure_Log.md`.
