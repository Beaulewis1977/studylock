# StudyLock — product and development handoff
> Original iOS proposal. See the [current project README](../README.md) for Android, iOS and SaaS build status.

**Version:** 1.0 | **Date:** 2026-11-23 | **Status:** proposed product, not implemented or tested

> Turn your smartphone into a distraction-free study companion until your work is done.

## Product
StudyLock is a premium, iPhone-first app for students, parents and adults. Start a timed focus session, temporarily shield distracting apps and supported websites, retain essential communication, and automatically remove StudyLock's restrictions when the session ends. Parent-managed sessions offer stronger controls using Apple's authorized family features. The app is not a replacement for emergency services or a full device-management system.

**Business model:** one-time paid App Store download, proposed US launch price $7.99 (owner approval required). No subscriptions, ads, paid feature tiers or required account. All released consumer features included. Core sessions run locally without internet. Remote functionality is a planned expansion subject to sustainable cost and feasibility; it must not compromise the one-time purchase model.

## Experience
- One-tap start after onboarding; presets 15/30/45/60/90/120 minutes and custom duration or end time.
- Homework, Study, School, Bedtime, Driving and Custom modes; Driving is manual and configured while parked, never an interaction task while driving.
- Large countdown, exact planned end time, accessible dark and light themes, protected settings, trusted-contact shortcuts and emergency help.
- Block distracting apps, games, social networks, browsers and supported websites; allow selected study tools, health and safety apps.
- Self-discipline and parent-managed modes, recurring schedules, breaks, reward minutes and local history. Local parent controls first; remote parent dashboard planned.
- Clear status about Apple communication limits: shortcut contacts are not an enforced phone-number allowlist. Native Screen Time communication restrictions require separate setup and may not track a StudyLock timer. Preserve native emergency access and essential callbacks.

## Build approach
Native Swift/SwiftUI with FamilyControls, ManagedSettings, DeviceActivity and shield extensions. No required server for V1. First establish authorization, safe blocking, reliable recovery and entitlement approval on physical iPhones. No full OS lock, private APIs, system passcode interception, surveillance or network kill switch.

## Read in this order
1. README.md (this file)
2. PRODUCT_REQUIREMENTS.md — scope and product decisions
3. IOS_TECHNICAL_ARCHITECTURE.md — implementation boundaries
4. UI_UX_SPECIFICATION.md — appearance and interaction
5. SECURITY_PRIVACY_SAFETY.md — non-negotiable safeguards
6. TESTING_ACCEPTANCE_CRITERIA.md — evidence and release gates
7. PRODUCT_ROADMAP.md — sequencing and paid product strategy
8. APPLE_API_REFERENCES.md — primary sources and unknowns
9. AGENTS.md — ongoing repository rules
10. INITIAL_AGENT_PROMPT.md — first agent assignment
11. UI_PREVIEW.html — offline, illustrative interactive UI prototype; not an iOS implementation.

## Start here
Give the entire directory to the development agent. Use INITIAL_AGENT_PROMPT.md. Its first assignment is to author engineering build documents and a verification plan, not to publish, purchase services or implement the production app. No development has been performed by this handoff.
