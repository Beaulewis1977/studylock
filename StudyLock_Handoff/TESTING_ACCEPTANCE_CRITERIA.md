# Testing and acceptance criteria
2026-11-23 | All results initially NOT RUN

## Evidence policy
Unit tests/fakes validate logic only. Simulator tests validate UI and navigation only unless an actual capability is demonstrated. Screen Time enforcement, call behavior, child authorization, extension callbacks, reboot and release require signed physical-device tests. Record commit SHA, device model, iOS version, Xcode/SDK, authorization mode, configuration, expected/actual behavior, timing, screenshots/logs (redacted), and pass/fail/not-run. Never label simulator evidence as real enforcement. No live emergency calls in ordinary tests.

## Required matrix
| ID | Test | Pass criteria |
|---|---|---|
| T01 | Individual authorization grant/deny/revoke | State accurate; denial prevents session; recovery clear. |
| T02 | Family Sharing child grant/deny and guardian revoke | Real consent path; supported deletion protections documented; normal student PIN gate works. |
| T03 | Targeted blocks | Selected social/game apps shielded, permitted apps usable. |
| T04 | Strict allow-selected policy | Verify supported apps; StudyLock, native Phone, essential health/accessibility available. |
| T05 | Browser and domains | Safari, third-party browser, webviews, links, search and widgets tested; gaps disclosed. |
| T06 | Native communication | Non-emergency calls in/out, FaceTime/messages behavior documented; shortcut labels truthful. |
| T07 | Apple communication setup | On supported OS versions, test approved/nonapproved ordinary numbers and timing; distinguish native downtime and app timer. |
| T08 | Emergency UI | Native SOS route and lock-screen emergency access verified without dispatch; no PIN; mock handoff; approved official testing if needed. |
| T09 | Timer presets and custom end | Correct validation, no <15m schedule; 12h manual cap; midnight tested. |
| T10 | Foreground expiry | Owned restrictions released; history exactly once. |
| T11 | Background / force-quit expiry | Exercise blocked app at expiry/first subsequent use; record callback and release delay. |
| T12 | Screen locked / idle across end | First device use reconciles; record delay; recovery accessible. |
| T13 | Reboot mid-session / after expiry | No indefinite lockout; valid session or safe recovery; test before/after first unlock. |
| T14 | Offline / airplane mode | Core policy and release work without network; native calls subject to connectivity. |
| T15 | Clock / timezone / DST | No silent extended lock; expected time policy; stale callbacks ignored. |
| T16 | Registration failure / store failure / crash mid-transition | No unregistered indefinite shield; rollback owned settings; truthful UI. |
| T17 | Duplicate / delayed / out-of-order callbacks | No stale policy reapply or clearing newer session; idempotent history. |
| T18 | Parent PIN / recovery | Wrong PIN rate-limited; normal stop/extend protected; safety release no PIN. |
| T19 | Permission loss / uninstall / app install | Actual OS behavior documented separately by mode; no claims beyond evidence. |
| T20 | Independent Apple/app restrictions | StudyLock cleanup does not clear unrelated settings; user sees distinction. |
| T21 | Recurring and overlapping schedules | Correct next occurrence, weekday, timezone; overlap rejected/resolved; no infinite extension. |
| T22 | Breaks and rewards | Short break gated; supported fallback works; caps/duplicate prevention; no weakening other policies. |
| T23 | Accessibility / UI | VoiceOver, large Dynamic Type, contrast, light/dark, Reduce Motion, touch targets, no clipping. |
| T24 | Privacy | No required network/account, no sensitive logs or unexpected data upload; delete/export tested. |
| T25 | Purchase / distribution | Paid app setup and signing; approved entitlements per target; review notes and privacy disclosures. |
| T26 | Driving preset | Setup only while parked; navigation/communication preserved; no distraction prompts. |
| T27 | Remote dashboard (P3 only) | Pairing/auth, offline/late command, replay, expiry, acknowledgement and safety recovery. |

## Release gates
G0: signed feasibility spike on actual iPhone(s), individual and child paths; release timing observations and emergency-safe policy, approval of honest communication model. If child device unavailable mark that mode blocked; do not ship as verified.
G1: core session lifecycle, local PIN/recovery, safe blocking, UI, offline and tests T01–T20/T23–T25 relevant to MVP. No open critical/high safety issue. No restriction lasting indefinitely; proposed test budget: aim for release within 5 seconds of first post-expiry device use under normal tested conditions, investigate any delay and block launch if safe recovery or release is unreliable. This is an engineering target, not an Apple guarantee.
G2: P2 schedules/breaks/rewards/driving/dashboard independently pass applicable tests; unsupported 5m automation withheld or labeled fallback. App Store metadata only includes verified functionality.
G3: distribution entitlement approval and successful archive/signing, TestFlight review where applicable, physical-device regression, privacy review, owner approval of release. No publishing automatically.

Minimum device plan: oldest supported iOS/device combination and current supported iOS, child and guardian devices in test Family Sharing group, at least two physical iPhones; additional combinations as resources allow. Use test accounts only. Maintain a known recovery route during every enforcement test; stop if any emergency path is impaired or an unrecoverable lock appears.
