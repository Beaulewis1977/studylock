# StudyLock kickoff for Abacus AI

Continue [Beaulewis1977/studylock](https://github.com/Beaulewis1977/studylock) in your hosted workspace. Your first deliverable is a downloadable Android debug APK I can try on my phone, built from an identifiable Git commit. You have access to the repository through the connection I give you. My Windows PC and physical phone are outside your workspace.

## Start here

Read the root `README.md` for current scope, then inspect the existing Kotlin/Jetpack Compose app in `android/`. Use `UI_PREVIEW.html`, `StudyLock_Handoff/UI_UX_SPECIFICATION.md`, and `StudyLock_Handoff/SECURITY_PRIVACY_SAFETY.md` for the visual design and safety requirements. The two files named `INITIAL_AGENT_PROMPT.md` describe an earlier iOS assignment. Preserve them.

## Build and check Android

1. Check out the current project and record the branch and commit. Use the checked-in Gradle wrapper and pinned stable dependencies. If a version must change, verify it against official stable release notes and keep the change small.
2. In a Linux workspace with a compatible JDK and Android SDK, run:

   ```sh
   cd android
   ./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleDebug
   ```

3. If your environment provides an emulator, start a session, leave and reopen the app, end it early, and verify that History shows one entry. Check that emergency help can open the dialer; return without placing a call. Keep the distinction clear in the UI: StudyLock runs the timer, and the user manages app pausing in Android’s Digital Wellbeing settings.
4. Fix reproducible defects with the smallest readable change that preserves the existing single-module design. Recheck the affected behavior. If you change source, return a reviewable branch or patch and identify the revision used for the APK.
5. Attach `android/app/build/outputs/apk/debug/app-debug.apk` as a downloadable artifact. Include its SHA-256, the build and test results, and which checks actually ran. If your workspace cannot build Android or export files, identify the missing capability and provide the shortest reproducible fallback. Keep generated binaries out of Git.

Give me a short checklist I can run on my own phone: install the APK, complete a 15-minute offline session, reopen the app, confirm one history entry, and check the Focus mode instructions against my device. Physical-phone verification stays pending until I report the result.

## Product direction

Android ships first. Native SwiftUI for iPhone follows when Mac and Apple developer access are available. The first SaaS scope includes a parent web dashboard for consent-based device pairing and session review, plus personal account sync across devices. RevenueCat is the selected billing provider; pricing is undecided. Keep the local timer and safety recovery usable offline. Store publication, paid infrastructure and live billing are outside this assignment.
