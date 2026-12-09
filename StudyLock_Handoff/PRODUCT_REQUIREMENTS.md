# Product requirements — StudyLock
Version 1.0 | Proposed baseline | 2026-11-23

## 1. Purpose and audiences
Reduce distractions without taking away safety-critical phone functionality. Primary buyers are parents of school-aged students and adults seeking self-discipline; secondary buyers are college students and schools. A student should be able to begin an approved homework session independently. Do not require homework verification, school integration, GPS or message access.

## 2. Scope and priorities
P0 = feasibility and safety gate; P1 = core sellable MVP; P2 = full paid V1 feature expansion; P3 = post-V1 feasibility-dependent features. P1 is not a public release until all safety gates pass. All supported P1/P2 features are included in the one-time price. P3 remains in the product vision, not an advertised launch promise.

| ID | Priority | Requirement | Acceptance summary |
|---|---|---|---|
| SL-01 | P0 | Native individual and child authorization | Real device evidence for each supported path; denial/revocation handled honestly. |
| SL-02 | P1 | Start a session with presets 15/30/45/60/90/120 min, custom duration or end time | Display preview and end time; initial maximum 12h per session; minimum 15m; reject invalid ranges. |
| SL-03 | P1 | Distraction policies | Selected apps/categories and strict allow-selected policy where supported; no promise of all system apps. |
| SL-04 | P1 | Website restrictions | Support domain filtering and browser shielding; test browser, embedded web and alternative entry surfaces separately. |
| SL-05 | P0/P1 | Timed release and recovery | Register release path before applying restrictions; use system callback plus reconciliation; never claim exact background timing. |
| SL-06 | P0/P1 | Essential communication | Preserve Phone/SOS and safety features; provide trusted-contact shortcuts; separate Apple Communication Limits setup guide. |
| SL-07 | P1 | Personal and parent-managed modes | Individual mode is voluntarily enforced; parent mode needs Family Sharing child authorization; no guaranteed tamper-proof claim. |
| SL-08 | P1 | Local parent PIN and recovery | Parent can stop, extend and configure; child cannot use in-app early release without PIN; PIN does not replace Apple security. |
| SL-09 | P1 | Strict mode | Prevent ordinary in-app cancellation, policy edits and bypass via shield buttons; recovery always available. |
| SL-10 | P1 | Homework/Study/Custom presets | Homework blocks entertainment; Study permits chosen educational apps and domains; Custom supports user policy. |
| SL-11 | P1 | Local history and completion | Session start/end, planned/actual durations, outcome and mode; no browsing history. |
| SL-12 | P2 | School and Bedtime modes | Recurring weekday schedules; preview next run, timezone, exceptions and end time. |
| SL-13 | P2 | Scheduled breaks | Optional focus/break cycles; 5-minute breaks desired but release/reapply must be proven; otherwise use supported 15m intervals or explicit manual restart. |
| SL-14 | P2 | Rewards | Optional local earned recreation minutes based on completed sessions, not verified homework; parent approval and caps. |
| SL-15 | P2 | Driving mode | Manual preset configured while parked; preserve navigation, calls and safety; no speed/location tracking or interaction prompts while driving. |
| SL-16 | P2 | Local parent dashboard | View configured schedules, completion summaries, end/extend sessions and adjust permissions using parent gate. |
| SL-17 | P3 | Remote parent dashboard | Secure pairing, explicit consent, command acknowledgement; no reliance for emergency recovery; assess Apple/cloud delivery constraints and ongoing costs. |
| SL-18 | P3 | Android and school distribution | Independent platform architecture, supervised-device options only if separately authorized; no consumer MDM assumption. |
| SL-19 | P1 | One-time purchase, offline operation | Paid download; no subscription, ads, mandatory login or server; local timer and settings work in airplane mode. |
| SL-20 | P1 | Accessible polished design | Dark/light theme, VoiceOver, Dynamic Type, clear non-color status and reduced motion. |
| SL-21 | P1/P2 | App installation/removal protection | Evaluate platform controls and side effects; child authorization protects app removal as supported; no blanket device restriction by default. |

## 3. Session rules
Default Homework preset: 60 minutes, strict distractions policy, native emergency access, trusted calls, no rewards/breaks unless enabled. Setup must show effective policy scope and communication limitation before start. End-time picker validates future timestamp and duration. Default max 12 hours for manually started sessions; school/bedtime scheduling must validate separately. No unbounded sessions.

Personal mode: standard sessions can end with confirmation; strict sessions hide routine cancellation but retain clearly documented recovery and acknowledge that iOS permission revocation remains possible. Parent mode: parent sets policy, PIN, duration limits, schedules and approved contacts; student can start a permitted preset; parent can stop or extend (bounded total duration) locally. No hidden or irreversible lockout.

If scheduling or authorization fails, do not claim a session started. Roll back only StudyLock-owned policies. If authorization is lost, display status and recovery. At expiry show release requested or released status as warranted; do not promise native restrictions from other apps or Screen Time were removed. Late callbacks and stale session data must not reapply expired restrictions.

## 4. Communication — essential distinction
Mode A: trusted-contact shortcuts, not enforced allowlist. Native Phone remains available and may allow arbitrary calls. Mode B: guided Apple Screen Time Communication Limits setup; user/guardian configures separately and confirms matching timing; may restrict messages and incoming calls as well. Do not claim verified configuration if no API can inspect it. No public API established for dynamically changing native call allowlists from our timer. If this is a mandatory product requirement, owner must approve the guided alternative or stop/rethink before release. Never use restricted contacts as the only safety route.

## 5. Rewards, history and schedules
Rewards: optional default off; proposed 10 minutes earned per 60 completed focus minutes, configurable by parent, cap 60 per day, no cash or transferable points. A reward never weakens another active restriction or Apple's settings; label unavailable redemptions. No reward for failed or early-ended sessions. Scheduled breaks are preauthorized, policy-based and not indefinite.
History: current week, last 30 days, completed/early-ended/recovery outcomes, total completed time. Local-only, default 90-day retention, user/parent clear controls. No grades or productivity judgments.
Schedules: allow weekday/time and pause dates; reject or explicitly resolve overlaps in V1, including manual sessions and midnight spans. No silent policy replacement. Show next session and schedule errors.

## 6. Non-goals
No browsing logs, message reading, keylogging, contact upload, camera/location tracking, anti-removal hack, private APIs, VPN traffic inspection, full OS lockdown, school LMS integration in core V1 or surveillance. No simulated emergency-call button that implies a call was made. No medical or safety guarantees.

## 7. Success and release
Core outcome: a parent/student can configure and start a useful focus session quickly, reach essential contacts, and recover from restrictions reliably. Proposed internal targets: start a configured session in <=3 taps; 100% of required emergency-access and recovery test cases pass; zero unresolved critical lockout defects. Measure via usability tests and local test evidence, not third-party tracking. Owner approves final launch scope, price, branding, OS support and communication limitation disclosure.
