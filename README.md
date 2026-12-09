# StudyLock

StudyLock is an Android-first focus app, with a planned native iPhone app and hosted service. The first Android build is for trying personal focus sessions on a phone. On both platforms, a session must have a finite end and a way to reach help without a PIN or internet connection.

| Part | Where to start | Status |
| --- | --- | --- |
| Android | [Android project](android/) | Native Kotlin and Jetpack Compose, one app module. |
| iPhone | [iOS architecture](StudyLock_Handoff/IOS_TECHNICAL_ARCHITECTURE.md) | Planned SwiftUI app. The first device experiment is authorization, shielding one selected app, and releasing it safely. |
| Hosted service (SaaS) | Product scope below | Planned. Mobile sessions and safety recovery work independently of the service. |
| Design and requirements | [UI specification](StudyLock_Handoff/UI_UX_SPECIFICATION.md) · [interactive preview](UI_PREVIEW.html) · [requirements](StudyLock_Handoff/PRODUCT_REQUIREMENTS.md) | Original handoff. The preview illustrates proposed controls, including features that still need platform validation. |

## First Android build

Choose Homework, Study or Custom, then choose a preset, a duration from 15 minutes to 12 hours, or an end time. The active screen shows the countdown, planned end, emergency help with a handoff to the dialer, and an early-end action. The timer survives closing the app. Restarting the phone safely ends an unfinished timer. History keeps the last 90 days of finished sessions on the device and can be cleared.

The modes label the session. Automatic app and website blocking, contact allowlists, parent enforcement, recurring schedules, breaks and rewards are still proposed. For the next Android device check, try the timer in airplane mode, leave and reopen it, check the dialer handoff, and test the Digital Wellbeing instructions on your phone. Return from the dialer without placing a call.

## Run Android on Windows

Open the **android** folder in Android Studio. Let Gradle sync, select the **app** configuration, and press **Run** with an emulator or a USB-debugging Android phone selected. The debug build uses a local debug key. You can test on your phone without a store account.

From PowerShell with the Android SDK installed and Android Studio in its default Windows location:

```powershell
cd android
$env:JAVA_HOME = "$env:ProgramFiles/Android/Android Studio/jbr"
.\gradlew.bat :app:testDebugUnitTest :app:assembleDebug :app:lintDebug
# With one authorized test device connected:
.\gradlew.bat :app:installDebug
```

The installable APK is `android/app/build/outputs/apk/debug/app-debug.apk`. Dependency downloads require internet on the development PC. Once installed, focus sessions run offline.

The December 8, 2026 build compiles against SDK 37.2, targets API 37, and supports installation from API 24. It pins Kotlin 2.5.0, Android Gradle Plugin 9.5.3, Gradle 9.9.3, Activity Compose 1.13.0 and the stable Compose BOM 2026.12.00. Android Studio Rabbit 3 supports this plugin. Gradle and AGP are newer than Kotlin’s published fully tested range. This project built and passed its checks with these versions on Windows. [Android 17 QPR2](https://developer.android.com/blog/posts/android-17-qpr-2-is-live-in-aosp) · [Android Gradle Plugin](https://developer.android.com/build/releases/agp-9-5-0-release-notes) · [Gradle 9.9.3](https://docs.gradle.org/9.9.3/release-notes.html) · [Kotlin compatibility](https://kotlinlang.org/docs/gradle-configure-project.html) · [Compose BOM](https://developer.android.com/develop/ui/compose/bom)

**Verification.** Eight unit tests passed. Lint reported zero errors and five suggestions about Kotlin syntax. On an Android 16 emulator the app started a session in airplane mode, resumed after a force-stop, opened the system dialer and Settings, recorded an early end, and kept history empty after deletion and relaunch. Rebooting during a session produced a recovery summary. The active timer and help controls were readable and reachable at 200% font scale. Physical-phone behavior, TalkBack and supervised-device controls still need separate verification.

## SaaS scope

The first hosted release has two jobs. A parent can pair a device with consent and review its session summaries in a web dashboard. An individual can sign in on a second device and see their own synced sessions. One account service and one session store can serve both. A parent’s access comes from the pairing relationship. A personal sign-in grants access to that person’s own data.

Start with finished sessions. Sync their stable IDs, mode, times and outcome on reconnect so a retry cannot count a session twice. Test offline completion, a second device, duplicate delivery, denied access to other households, unpairing and deletion. App usage, contacts and browsing activity are outside the sync payload. Keep the countdown, system settings and safety release on the phone.

**RevenueCat** is the selected provider for paid entitlements. Once accounts and products exist, use the same opaque StudyLock account ID across Android, iOS and web in one RevenueCat project. The service should verify paid access independently of the device and continue checking who owns each record. Test purchases, restores and account switching in a sandbox. Pricing, purchase type and which features need payment are open. [RevenueCat customer identity](https://www.revenuecat.com/docs/customers/identifying-customers) · [Entitlements](https://www.revenuecat.com/docs/getting-started/entitlements)

## What each platform can do

Android owns its Digital Wellbeing settings. On supported phones, people can choose distracting apps in **Settings → Digital Wellbeing → Focus mode** and turn pausing on or off there. The Android build tracks the session locally. Its timer does not activate Focus mode or release apps paused by Android. Privileges used to suspend packages on managed devices are outside the personal-phone build. [Google’s Focus mode guide](https://support.google.com/android/answer/9346420) · [Android device policy API](https://developer.android.com/reference/android/app/admin/DevicePolicyManager#setPackagesSuspended(android.content.ComponentName,%20java.lang.String%5B%5D,%20boolean))

The iPhone design uses Apple’s Screen Time APIs. When a Mac and signed test iPhone are available, verify personal and family authorization separately, then check shielding, expiry after locking or restarting the phone, and access to Phone and emergency help. Distribution needs Family Controls approval for the app and applicable extensions. [Apple’s entitlement process](https://developer.apple.com/documentation/familycontrols/requesting-the-family-controls-entitlement) · [iOS device test matrix](StudyLock_Handoff/TESTING_ACCEPTANCE_CRITERIA.md)

Use the same session rules, design tokens and acceptance criteria across platforms. Keep OS permissions, settings and recovery native to each phone. The original iOS-first sequencing and kickoff prompt in the [handoff](StudyLock_Handoff/README.md) are historical.
