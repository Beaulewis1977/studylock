# Product roadmap and one-time purchase strategy
2026-11-23 | Planning, not time or revenue guarantees

## Commercial positioning
StudyLock (working name, not trademark cleared): “Focus now. Reconnect when you're done.” Paid iPhone app for families and individuals who want temporary, non-surveillance focus controls. Suggested US price $7.99, test owner-approved $4.99/$9.99 alternatives before launch; no monthly subscription, ads, in-app upsell, required account or sale of personal data. One purchase includes all released consumer functionality. Apple supports an upfront paid model; actual proceeds depend on taxes, storefront and applicable Apple terms. Do not promise family sharing, perpetual cloud services, lifetime OS support or cross-platform purchases unless approved and implemented.

## Phases
| Phase | Deliverables | Exit gate |
|---|---|---|
| 0: Planning | Build docs, API verification, scope and owner decisions | Owner approves plan; no code yet. |
| 1: Feasibility | Small signed native spike, Family Controls authorization, selected app shields, strict exceptions, release/recovery, communication tests | G0; request distribution entitlement early with authorized account holder. |
| 2: Core MVP | Onboarding, countdown, app/site policies, trusted shortcuts, parent PIN, local history, offline, accessibility | G1; internal build, not public launch. |
| 3: Full paid V1 | Recurring school/bedtime, custom/study/driving presets, approved breaks and rewards, local parent dashboard, polish | G2; all feasible P1/P2 features included, no paywall. |
| 4: Release | Entitlement approval, TestFlight, review package, support/recovery docs, store listing | G3; owner authorizes submission and price. |
| 5: Expansion | Remote parent control research, Android, iPad, school distribution; optional platform sync | New owner approval, cost and safety evaluation. |

## Scope trade-offs
Native contact allowlisting tied to StudyLock's arbitrary timer is the principal differentiator but currently not established. Release can proceed only if owner approves honest guided Screen Time integration instead, and device testing supports it. No advertising of a full lock or exclusive 911/approved calling without evidence. Five-minute automated breaks are a feasibility-dependent feature; a 15-minute or manual fallback is acceptable only if clearly labeled and owner-approved. Remote dashboard remains in the product vision; local dashboard is included in V1. Evaluate CloudKit or low-cost infrastructure for remote management and model ongoing costs before promising it. Do not require remote service for core safety or shift to subscription without explicit product decision. Android may be a separate paid app subject to owner decision.

## Launch checklist
Brand clearance and name availability; market/competitor review using current App Store listings (do not rely on prior unverified names/prices); privacy and child-safety review; support email/site and recovery guide; localization and age rating; review screenshots that reflect actual features; entitlement and signing approval; pricing and paid app agreement; owner approval before public release.

## Proposed marketing copy (only after evidence)
“Homework time without the distractions. Choose a focus session, temporarily restrict distracting apps, and keep essential communication available. StudyLock puts focus first — one purchase, no subscriptions or ads.” Add explicit caveat: iOS permission mode affects enforcement; communication limits are configured separately using Apple Screen Time. Never claim impossible-to-bypass or guaranteed emergency delivery.
