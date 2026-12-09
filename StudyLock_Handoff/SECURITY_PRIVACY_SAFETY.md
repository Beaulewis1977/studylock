# Security, privacy and safety requirements
2026-11-23 | Release-blocking baseline

## Safety invariants
- Native emergency calling, Emergency SOS, emergency texting where available, emergency callbacks and medical/safety access must not be intentionally restricted. Keep native Phone access. Provide local emergency instructions; never claim connectivity or emergency dispatch is guaranteed.
- Trusted contacts are conveniences, not the only route to help. Do not force 911 as the only call option. Allow relevant accessibility, medical, navigation and safety tools. Explain native Communication Limits may affect incoming calls and messages.
- Emergency help and safety recovery are accessible without parent PIN. A safety release should clear only StudyLock-owned restrictions, be clearly labeled and record a local recovery outcome; it may be a bypass, which is preferable to unsafe lockout. Parent-only normal early release is distinct from safety recovery.
- No real emergency call or text during ordinary testing. Use simulated UI and non-emergency test contacts; arrange authorized emergency testing only through applicable official procedures.
- Do not use private APIs, MDM enrollment, device exploits, profiles, VPN interception, accessibility abuse, silent dialing or system passcode interception. No hidden control of another adult's phone.

## Threat model
| Risk | Mitigation / honest limit |
|---|---|
| Student ends session through normal UI | Parent PIN; strict policy and shield actions; recovery remains available. |
| User revokes permissions or deletes app | Individual mode cannot guarantee prevention; child authorization offers stronger protections; verify on supported OS. |
| Clock change, reboot, missed callback | Persist expiry/generation, reconcile on use and launch, bounded time policy, safe cleanup; no permanent lock. |
| Parent forgets PIN | Document safe recovery with guardian authorization where supported; never make a PIN the sole recovery mechanism. |
| Stale callback or race | Idempotent transitions, generation checks, atomic shared state, only owned stores. |
| Child discovers PIN | Keychain verifier, salted slow KDF using vetted implementation, constant-time comparison, rate limit attempts; no PIN in logs. |
| Parent coerces or misuses controls | Clear consent and authorization, age-appropriate design, visible active state, accessible safety release; no covert tracking. |
| Other restriction apps / Screen Time | Explain independent settings, do not clear or claim control over them. |
| Browser/notification/widget bypass | Test supported surfaces, disclose gaps; no claim of full OS lock. |
| Remote command replay or impersonation | Future only: device pairing, per-device credentials, authenticated commands, replay defense, bounded TTL, local recovery. |

## Privacy by design
Collect only on-device policy tokens, contact shortcuts, schedule and history metadata. No account or upload for V1. No reading SMS, calls, contacts wholesale, browsing history, keystrokes, GPS, microphone or camera. Use manual contact entry or user-selected contact picker rather than broad address book access where possible. Keep local data in protected storage; avoid secrets in diagnostics. Default 90-day session history retention; delete local history and reset settings with appropriate gate; resetting must first safely clear owned restrictions. No ad SDK, third-party analytics, data resale or cross-app tracking. No remote parent dashboard at launch unless separately approved and privacy/security reviewed.

## Child privacy and release review
Document intended audience, App Store age rating and category, applicable child privacy obligations including COPPA where relevant and local privacy law, consent and data handling. Do not assume a local-only design automatically satisfies legal obligations. Prepare accurate privacy policy, App Privacy disclosures, review notes and permission copy before submission. If school or remote deployment later adds data collection, perform fresh compliance and threat review.

## Incident / recovery design
Use a dedicated recovery screen available from active session and on relaunch. Explain how to access native emergency services first. Clear StudyLock-owned settings for recoverable failures; never alter Apple's Screen Time or other apps. Provide explicit status if permission or OS behavior prevents confirmation. Show separate guidance for personal revocation or guardian-assisted child recovery. Record sanitized outcome; optional local diagnostics export. No lock should be activated without a validated release schedule and known recovery route.
