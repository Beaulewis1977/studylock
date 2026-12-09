# iOS technical architecture
Proposed, not built | 2026-11-23

## Platform and targets
Use native Swift and SwiftUI. Candidate minimum iOS 17 (validate market/SDK availability; iOS 16 introduced individual authorization and named stores). Use current supported Xcode and SDK on macOS; pin actual toolchain and deployment target in build docs. Windows agents may author files but cannot establish signed iOS build or device behavior without an authorized Mac and devices. Prefer Apple frameworks and no third-party SDKs.

Targets: StudyLock app; DeviceActivityMonitor extension; ShieldConfiguration extension; ShieldAction extension if needed. Optional DeviceActivityReport extension only if a later requirement actually needs it; local session history needs no report extension. Shared App Group, Family Controls capability and signing for each applicable target. Request distribution entitlement separately for app and each Screen Time extension; approval is not guaranteed. Do not invent Team ID, bundle ID, signing profiles or provisioning credentials.

## System architecture
```
SwiftUI screens / view models
    |  SessionCoordinator / PolicyCompiler / ScheduleCoordinator
    |  AuthorizationService / ContactLauncher / ParentGate
    +-- Shared state repository (App Group, versioned atomic snapshots)
    +-- Keychain (parent verifier / recovery secrets as needed)
    +-- ManagedSettingsStore (StudyLock-owned named stores only)
    +-- DeviceActivityCenter (validated schedules)
               | DeviceActivityMonitor extension
               | ShieldConfiguration + ShieldAction extensions
               +-- shared session state + owned stores
```
Use protocol boundaries for clock, scheduler, authorization, store, repository and contact launcher so logic tests use fakes. Share pure domain logic between app and monitor. Keep extension work bounded, synchronous where appropriate, no network dependency. Choose documented extension lifecycle behavior; verify before adopting new APIs.

## Authorization and policy compilation
AuthorizationCenter requestAuthorization(for:) with individual or child member as appropriate. Child flow requires guardian approval in Family Sharing. Observe authorization status and reconcile at launch/foreground. FamilyActivityPicker handles opaque application/category/domain tokens; do not assume bundle IDs, identity disclosure or arbitrary system app enumeration. Store tokens locally; support reselection on invalidation. For strict mode evaluate shield applicationCategories .all(except:) and verified web policies. For targeted mode use explicit token sets. Apple documents the app itself as exempt from .all; other safety/system app availability requires tests. Do not blanket-enable installation/removal or account restrictions without owner approval and recovery tests.

Website policies: ManagedSettings webContent filter (all except domains or specified domains), domain shields as appropriate; choose policy based on tests, not claims of network-level enforcement. Do not block needed health, communications or safety flows. Distinguish permitted apps from permitted network traffic. ContactLauncher uses normal system call handoff and confirmation; no dial interception. Native SOS instructions always reachable. No hardcoded global 911 number; US-first copy, native emergency instructions elsewhere.

## Data model (candidate)
- Profile: id, authorizationMode, approved settings, locale/timezone preference, safety acknowledgement version.
- Policy: id, version, blockMode, opaque selections, allowed app/domain selection, trustedContacts references, optional app install control, break/reward rules.
- Session: UUID/generation, mode, policy snapshot, startedAt, intendedEndAt, scheduleID, status, releaseReason, lastReconciledAt, policyApplied flag (not proof of OS effect).
- Schedule: id, weekdays, start/end components, timezone semantics, enabled, policy id/version, next occurrence, pause dates.
- HistoryEntry: session id, planned/actual times, outcome, mode, aggregate reward result.
- TrustedContact: id, display label, normalized number, optional local contact reference; no upload.
- RewardLedger: earned/redeemed events, cap and idempotency key.

App Group storage: atomic file replacement with explicit interprocess coordination, schema version and corruption handling. Store only minimum extension-required data, protect file data appropriately, test after device reboot before first unlock. Choose SQLite/atomic files after spike; no assumption that SwiftData is safe for cross-process coordination. Parent PIN verifier in Keychain, not plaintext/shared preferences; avoid sharing it with extensions. Document data migration and fail-safe cleanup. Swift concurrency actors alone do not synchronize multiple processes.

## Session lifecycle
`idle -> preparing -> active -> ending -> completed/earlyEnded/recovered` with `authorizationLost` and `error` states. Use unique generation and owned activity identifiers; reject stale events. Do not present active until registration and intended store configuration succeed (effective OS blocking still must be verified by device tests).

1. Validate consent, authorization, duration, safety policy, schedule conflicts and recovery route.
2. Persist preparing record and intended expiry; register system schedule first. Validate nextInterval and errors; minimum monitoring interval 15 minutes. Reject unrepresentable timing rather than leaving a shield with no release path.
3. Apply named store restrictions immediately for manual start. For scheduled start, extension validates current time and record before applying. Atomically mark intended policy active; reconcile crash between steps. Roll back on error.
4. Countdown derives from persisted intended end date, not decrement-only UI timer. Use monotonic elapsed observations where valid; handle clock/timezone changes with bounded recovery, never silently extend lockout.
5. On intervalDidEnd, app foreground, relaunch, parent end or recovery: idempotently clear ONLY the owned store for the matching generation, persist outcome, stop relevant monitoring, reconcile. Stopping monitoring can itself cause end callback; ensure race safety. Never erase another app's settings.
6. Apple callbacks depend on device use; no guarantee of exact wall-clock execution. Design late/duplicate/missing callback handling and a visible recovery route. No background timer, notification, BGTask or remote push is the sole release mechanism.

## Schedules, overlaps and breaks
Start with one active session and non-overlapping schedules; reject conflicts explicitly. Use bounded owned stores and activity identifiers, no unbounded per-session leakage. If later supporting concurrent policies, compile deterministic intersection and test independent expiry. Calendar behavior and DST must be specified; propose recurring local wall-clock time, active manual sessions bounded by original intended end. Five-minute breaks require a separate feasibility spike because monitor intervals are at least 15 minutes; never use unsupported timing or fake background execution. Fallback: 15-minute breaks or deliberate user restart, labeled clearly.

## Offline and future remote mode
Core has no account, API, backend, ads, push requirement, analytics dependency or network permission beyond normal iOS behavior. Local notifications optional; notifications not enforcement. Remote management is a post-V1 candidate: assess CloudKit or minimal service, device pairing/auth, signed idempotent commands, server timestamps, acknowledgement and offline pending status. No promise of instantaneous delivery, silent background execution or unlimited hosted costs. Local recovery independent. Do not provision cloud resources until owner approves.

## App Store and observability
Paid upfront app, no StoreKit purchase UI needed for basic paid download. Consider Family Sharing availability/configuration with owner; do not claim verified eligibility. Log only non-sensitive status/error codes and local timing; user-initiated redacted diagnostic export. Include privacy manifest as applicable, accessibility, release entitlements, review notes and exact feature limitations. No real user tokens or contacts in fixtures.
