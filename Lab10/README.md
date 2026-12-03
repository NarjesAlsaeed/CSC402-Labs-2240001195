# Lab 10 — Save Your Tasks with Room (Lecture 10 Build Guide)

`StudyPlanner/` is a **copy** of the Lecture 8 project (`/StudyPlanner2`). The original folder was not changed.
Package / applicationId: `com.example.studyplanner` (same as the Lecture 8 project, as the guide expects).

## How to open
Android Studio → **File → Open** → `Lab10/StudyPlanner` → Gradle sync → Run ▶.
Note: Lab10, Lab12 and StudyPlanner2 share the applicationId, so installing one replaces the other on the emulator.

## Build Guide steps done
| Step | File | Done |
|---|---|---|
| 1 | `build.gradle.kts` (Project) | `id("com.google.devtools.ksp") version "2.3.7" apply false` |
| 2 | `app/build.gradle.kts` | `id("com.google.devtools.ksp")`, Room `2.8.5` runtime + `ksp(room-compiler)` |
| 3 | `StudyTask.kt` | `@Entity(tableName = "study_tasks")`, `@PrimaryKey(autoGenerate = true)`, `@ColumnInfo(name = "is_done")` |
| 4 | `StudyTaskDao.kt` | new: `getAllTasks(): Flow`, `insert`, `update`, `delete` |
| 5 | `StudyDatabase.kt` | new: `@Database`, `getDatabase()` singleton, file `study_database` |
| 6 | `TaskRepository.kt` | new: `allTasks`, `add`, `setDone`, `delete` |
| 7 | `FakeTaskRepository.kt` | deleted |
| 8 | `TodayViewModel.kt` | `AndroidViewModel`, collects the Flow, `onAddTask`, `onTaskCheckedChange` |
| 9 | `TodayScreen.kt` | `AddTaskRow`, `onAddTask`, empty-list message |

### Delete a Task (Lecture 10 Lab, referenced by the Lecture 12 guide)
- `TodayViewModel.onDeleteTask(task)` → `repository.delete(task)` → snackbar "Task deleted".
- `TaskRow` has a trash `IconButton` (icon `res/drawable/ic_delete.xml`, content description `Delete <title>`).
- `TodayScreen` has an `onDeleteTask` parameter, and `TodayRoute` passes `onDeleteTask = { task -> viewModel.onDeleteTask(task) }`.
- **Unverified:** the Lecture 10 Lab sheet ("Delete a Task") was not in `CSC402_Requirements`. This version follows the hints in the Lecture 12 guide (Steps 9 and 10 tips). Compare it with the real sheet if you have it.

Not done (optional): the "Clear done" challenge and Experiments 1–4.

## Build and test results (3 Dec 2026)
- `./gradlew assembleDebug` — **BUILD SUCCESSFUL**.
- Emulator Pixel_10 (API 37), after a clean uninstall:
  1. First start → "No tasks yet. Add your first one above." ✔
  2. Added "Lab 8 report", "Read Chapter 10", "Revise SQL joins" → appear in order, "Task added" ✔
  3. Tapped Add with an empty field → nothing added ✔
  4. Ticked "Lab 8 report" → ticked, "Marked as done" ✔
  5. Deleted "Read Chapter 10" → removed, "Task deleted" ✔
  6. Closed the app fully (`adb shell am force-stop`, process confirmed gone), opened it again → 2 tasks still there and "Lab 8 report" still ticked ✔
- Not tested by me: rotation, the Database Inspector view (Step 11), restarting the emulator.
- Screenshots in `screenshots/`: `01_three_tasks_added.png`, `02_task_marked_done.png`, `03_task_deleted.png`, `04_after_restart_persisted.png`.

## Still to do by the student
- [ ] Optional: open App Inspection → Database Inspector and take a screenshot of `study_tasks` (Step 11).
- [ ] Check the Delete a Task requirements against the real Lecture 10 Lab sheet.
- [ ] Review `AI_Use_Disclosure_Log.md`.
