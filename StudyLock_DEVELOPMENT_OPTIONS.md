# StudyLock — iOS development options
**Project supplement | v1.0 | November 23, 2026**

## Recommendation
Keep developing on the existing Windows PC with Claude Code or Codex. Rent macOS only for native builds and tests at first. Buy a Mac mini later if sustained usage justifies it. This does not change StudyLock's local-first, one-time-purchase product model.

## Options and estimated costs (USD)

| Option | Cost | Best use |
|---|---|---|
| Windows + existing agents | No additional Mac cost | Planning, Swift source, mocks, portable logic tests and code review |
| NoMac on-demand | $0.90/hour; $10 minimum prepaid credit | Interactive native builds and simulator tests via MCP, CLI or SSH |
| Dedicated cloud Mac | Budget $75–$150/month | Sustained agent work; confirm admin access and usage terms |
| GitHub Actions macOS | $0.062/minute when billed; quotas vary | Required PR and release checks, not interactive development |
| Xcode Cloud | 25 compute hours/month included with paid Apple membership | Automated builds, tests and TestFlight after initial Xcode setup |
| Own Apple Silicon Mac mini | Compare current offers; budget roughly $600–$1,500 | Permanent development server and local device testing |

NoMac advertises the same $0.90/hour for full Mac and simulator sessions as of this review. At that rate, 10/50/100 hours cost $9/$45/$90, respectively, before any other fees. Confirm billing and storage terms before purchase. Provider capabilities are advertised, not independently tested. Apple Developer Program membership is normally $99/year in the US, separate from compute costs.

## Hardware if purchasing later
An M4 or newer Apple Silicon Mac mini with 16 GB RAM is sufficient for StudyLock. Prefer 24–32 GB for parallel agents, builds and simulators. A 256 GB internal SSD is workable with a 1–2 TB external USB-C or Thunderbolt SSD (APFS for Mac-only development); 512 GB internal is more comfortable. Keep adequate internal free space for Xcode, simulator runtimes and macOS updates. Use an HDD for backups, not active builds. Verify the chip in About This Mac: Apple M-series, not Intel. Check current Xcode compatibility and used-device Activation Lock/MDM status. Connect from Windows using SSH or secure remote desktop.

## What each environment can prove

| Test | Windows | Mac + iOS Simulator | Physical iPhone |
|---|---|---|---|
| Portable logic / mocked restrictions | Yes | Yes | Yes |
| Native SwiftUI compile, navigation, UI tests | No native build | Yes | Yes, signed build |
| Real Screen Time enforcement and child authorization | No | Not acceptance evidence | Required |
| Emergency access, reboot, offline and timed release | No | Limited; not conclusive | Required |

Claude Code and Codex can operate Apple's simulator through supported integrations, but the native toolchain runs on macOS, not Windows. Browser previews are not iOS acceptance tests. TestFlight is a convenient way to install signed remote builds on a real iPhone; distribution requires Apple approval of Family Controls for the app and applicable extensions. Verify emergency access safely without placing unnecessary calls to 911. Approved-contact-only calling remains a feasibility question; do not claim that the public API enforces it.

## Agent workflow and spending rules
1. Complete build documents and mockable logic locally. Review provider security, billing, persistence and current setup instructions before connecting any MCP/CLI service.
2. With owner approval, start one on-demand Mac for the feasibility spike. Use a dedicated branch and exact source commit; run only required native checks. Capture build logs, simulator results and limitations.
3. Request Family Controls distribution approval early. Use a signed build on a spare/authorized iPhone (and child/guardian setup where applicable); validate blocking, automatic release, override, offline/restart behavior and safe communication. Do not treat simulator success as proof.
4. Commit and push approved source changes; preserve test artifacts and logs. Stop rented sessions immediately after work, even on failure. Verify shutdown and record actual billed time/cost.
5. Proposed initial owner-approved cloud budget: $10 total, not per agent. No automatic top-ups, parallel paid sessions, unnecessary reruns or paid CI escalation without explicit approval. Stop if the remaining budget cannot cover the next required test. Never expose signing keys or credentials in logs or Git; use least-privilege access. No App Store submission without owner approval.

## References and setup links
- NoMac: https://nomac.app/ and https://nomac.app/install (review current agent integration instructions).
- Mac rental alternative: https://www.macincloud.com/
- GitHub runner rates: https://docs.github.com/en/billing/reference/actions-runner-pricing
- Xcode Cloud: https://developer.apple.com/xcode-cloud/
- Apple Developer Program: https://developer.apple.com/programs/
- Family Controls distribution: https://developer.apple.com/documentation/familycontrols/requesting-the-family-controls-entitlement
- Mac mini: https://www.apple.com/mac-mini/

This supplement guides infrastructure decisions; it does not authorize purchases, cloud access, signing or releases. Prices and capabilities may change.
