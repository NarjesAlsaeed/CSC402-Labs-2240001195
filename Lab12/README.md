# Lab 12 — Focus Banner and Daily Reminder (Lecture 12 Build Guide)

`StudyPlanner/` is a **copy** of the finished `Lab10/StudyPlanner`. Room, add, tick and **delete** are all kept.
Package / applicationId: `com.example.studyplanner`.

## How to open
Android Studio → **File → Open** → `Lab12/StudyPlanner` → Gradle sync → Run ▶ on an emulator with Android 13 (API 33) or newer.

## Build Guide steps done
| Step | File | Done |
|---|---|---|
| 1 | `app/build.gradle.kts` | `androidx.work:work-runtime-ktx:2.12.0` |
| 2 | `AndroidManifest.xml` | `POST_NOTIFICATIONS` permission |
| 3 | `res/drawable/ic_notification.xml` | bell icon (Material "notifications" vector) |
| 4 | `AirplaneMode.kt` | `AirplaneModeReceiver`, `isAirplaneModeOn`, `rememberAirplaneModeOn` with `DisposableEffect` |
| 5 | `NotificationHelper.kt` | channel `study_reminders` + `showReminder` with permission check |
| 6 | `NotificationPermission.kt` | `AskNotificationPermission` |
| 7 | `StudyTaskDao.kt` | `countUnfinished()` |
| 8 | `ReminderWorker.kt` | `CoroutineWorker` + `scheduleDailyReminder` (unique periodic work `daily_reminder`, KEEP, battery not low) |
| 9 | `TodayViewModel.kt` | `onRemindMe()` (one-time work, 10 s delay); `onDeleteTask` kept |
| 10 | `TodayScreen.kt` | `isFocusMode`, Focus mode `Card`, **Remind me** button; delete button kept |
| 11 | `MainActivity.kt` | `createReminderChannel(this)`, `scheduleDailyReminder(this)` |

Not done (optional): Experiments 1–5 and the "Charging" banner challenge.

## Build and test results (3 Dec 2026)
- `./gradlew assembleDebug` — **BUILD SUCCESSFUL**.
- Emulator Pixel_10 (API 37), installed over the Lab 10 app (so the Room data from Lab 10 was still there):
  1. First open → "Allow StudyPlanner to send you notifications?" → tapped Allow (permission shows `granted=true`) ✔
  2. Airplane mode **on** → Focus mode card appeared; **off** → card disappeared ✔ (airplane mode was switched with `adb shell cmd connectivity airplane-mode enable/disable`, which sends the same system broadcast; not with the Quick Settings tile)
  3. One unfinished task → tapped **Remind me** → "Reminder in 10 seconds. Close the app!" → swiped the app away in Recents (process confirmed not running) → notification "Study Planner — You have 1 unfinished tasks." arrived ✔
  4. Ticked every task → Remind me → swiped away → worker finished with SUCCESS (logcat) and no new notification was posted ✔
  5. Daily work: `dumpsys jobscheduler` shows the `ReminderWorker` job scheduled about 24 h ahead with the `BATNOTLOW` constraint ✔ (the Background Task Inspector itself was not opened)
  6. Add and delete still work ✔
- Screenshots in `screenshots/`: `01_notification_permission_dialog.png`, `02_focus_card_airplane_on.png`, `03_focus_card_gone_airplane_off.png`, `04_remind_me_snackbar.png`, `05_reminder_notification.png`, `06_delete_still_works.png`.

## Still to do by the student
- [ ] Optional: Background Task Inspector screenshot (`daily_reminder` ENQUEUED).
- [ ] Optional: try the airplane icon in Quick Settings yourself, and Experiment 1 (notifications off → no crash).
- [ ] The exact Lab 12 assignment sheet was **not** in `CSC402_Requirements`; only the Build Guide was followed. Check for extra requirements.
- [ ] Review `AI_Use_Disclosure_Log.md`.
