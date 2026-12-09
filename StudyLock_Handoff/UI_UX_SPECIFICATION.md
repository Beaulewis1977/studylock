# UI/UX specification
StudyLock | Proposed design system | 2026-11-23

## Design direction
Premium, calm, simple and native. Dark navy background, slate cards, blue primary action, pale blue countdown ring, mint trusted-call icons and red reserved for emergency help. Use SwiftUI adaptive system typography, SF Symbols, rounded corners and substantial whitespace. Support light mode and system preference. Avoid childish cartoons, punitive wording and clutter. The product is a tool, not a punishment.

| Token | Dark | Light |
|---|---|---|
| Background | #101820 | #F4F7FA |
| Surface | #202E3B | #FFFFFF |
| Primary text | #FFFFFF | #142334 |
| Secondary text | #B3C0CE | #47596B |
| Primary action | #2966AE | #245DA1 |
| Accent / ring | #78BBFF | #245DA1 |
| Success / contact icon | #86D4AD | #176B45 |
| Emergency action | #9F252C | #9F252C |
| Track / divider | #344658 | #D7E0EA |

Spacing: 4/8/12/16/24/32 pt; outer padding 20 pt; card radius 18 pt; minimum 44x44 pt targets, 52–56 pt primary buttons. Countdown 52–64 pt scalable with tabular digits. Test contrast, text scaling and VoiceOver. No fixed layout that clips text. Respect Reduce Motion; ring is decorative and countdown has accessible textual value.

## Navigation and screens
1. Welcome: logo (lock + book concept), title, message “Make time for what matters.” Continue, privacy note, no account. 
2. Choose setup: “For myself” or “For my child”; child authorization explanation and native consent, not imitation. Permission denied screen with retry/settings guidance and no false success.
3. Configure: select mode/policy, FamilyActivityPicker, trusted contacts manually or via contact picker; essential-app safety checklist; separate Apple Communication Limits walkthrough. Parent setup creates PIN and recovery path. Review and finish.
4. Home: top StudyLock wordmark, status, mode selector and duration chips, end-time option, restriction summary and strict toggle (parent-managed values read-only for student). Primary start CTA; Home / Schedule / History / Settings navigation. Parent dashboard behind gate.
5. Active session: top lock icon and mode, large circular countdown, planned end time, concise list of restrictions, trusted contact cards, emergency help, parent override or recovery link. No tabs that permit unauthorized settings edits. Native Phone remains accessible. Do not show “calls restricted” unless separately configured/confirmed and qualified.
6. Shield screen: system-provided layout with permitted custom configuration. “You're in Homework Mode. This app is unavailable during your session.” Primary action closes/dismisses according to supported shield API. Never promise shield can open StudyLock or dynamically display live time unless tested. No unlock action bypass.
7. Session completion: “Focus session complete”; planned/actual time, reward earned if eligible, “Done” and start another session. If OS or release state uncertain, show recovery instead of claiming full device restored.
8. Schedules: weekly rows, mode, next start/end, enable toggle, create/edit, conflicts and timezone information. Parent gate when required.
9. History: simple weekly focus minutes and completed sessions, list of past sessions, optional local delete/export. No monitoring content or competitive leaderboards.
10. Parent dashboard: session status, start/extend/end, permitted apps/contact setup, schedules, reward limits, PIN/recovery, history. Remote tab only when actual feature ships; no fake live status.
11. Settings/help: authorization status, setup type, policy editor, emergency guidance, privacy, recovery and restore app settings. Show Apple-controlled versus StudyLock-controlled restrictions.
12. Driving mode: configure when parked; active screen emphasizes “Do not interact while driving.” Preserve navigation and communication as verified; no interaction rewards while driving.

## Primary wireframes
```
┌──────────────────────────────┐
│ StudyLock          Settings  │
│ Start a focus session        │
│ ┌──────────────────────────┐ │
│ │       [book icon]        │ │
│ │       Homework Mode      │ │
│ │          60 min          │ │
│ │    Ends at 5:30 PM       │ │
│ └──────────────────────────┘ │
│ [15] [30] [45] [60] [90]     │
│ [120] [Custom] [End time]    │
│ Block social media     ON    │
│ Block games            ON    │
│ Block browsing         ON    │
│ Strict mode            ON    │
│ [ Start homework session ]   │
│ Home Schedule History Settings│
└──────────────────────────────┘
┌──────────────────────────────┐
│       [lock] Homework Mode   │
│         ╭──────────╮         │
│         │  42:00   │         │
│         │ REMAINING│         │
│         ╰──────────╯         │
│       Ends at 5:30 PM        │
│      Distractions shielded   │
│ [phone] Call Mom             │
│ [phone] Call Dad             │
│ [ Emergency help / SOS ]     │
│        Parent override       │
│ Native Phone stays available │
└──────────────────────────────┘
```
The HTML preview demonstrates this look and is not operational phone-control software. Use it as visual reference, not a technical implementation.

## Copy and states
Use “Planned end” when scheduling uncertainty exists. “StudyLock restrictions removed” only when app cleanup succeeds; other settings may still apply. “Trusted contacts are shortcuts; Apple Screen Time is needed to limit who can call or message.” “Authorization required — no session started.” “Session ended; some restrictions may remain. Open recovery.” On extension/system errors show actionable guidance. No shame, no deceptive success, no security guarantees. Emergency help must be reachable in one tap from active UI and must never require PIN.
