# StudyLock — repository instructions for agents
Read README.md and all handoff specs before changing files. Treat this package as proposed product requirements, not implementation evidence. Safety and platform constraints override cosmetic/product preferences. If conflict, preserve emergency access and recovery, disclose limitation and request owner decision when necessary.

## Work rules
- First assignment is documentation/planning only; no production implementation until owner authorizes a phase. Inspect actual repo state, branch and SHA; do not assume existing code, paths, tools or accounts.
- Native Swift/SwiftUI; use documented public Apple APIs and minimal dependencies. Verify actual SDK signatures before implementation. Do not implement private APIs, device management tricks, covert monitoring or network interception.
- Preserve existing repository changes and history. Never reset, force-push, rebase shared history, delete worktrees or overwrite unrelated files. Use a bounded branch/worktree if existing repo is nonempty and owner approves. No automatic commits/push/PR/merge/deployment unless assigned.
- No paid services, subscriptions, production resources, Apple account actions, entitlement submission, certificates, device enrollment, App Store submission or cloud provisioning without explicit approval. Do not request secrets in chat or write secrets in repo.
- Do not simulate successful OS enforcement. Record exact tests, commands, SHA, OS/device and outcomes. If no macOS or signed device, mark not run and stop at the phase gate. Never claim simulator tests establish family controls or emergency access.
- Keep core local and account-free, one-time purchase, no ads/tracking. No mandatory cloud. P3 remote/school/Android are separate approvals.
- Protect native emergency routes and callbacks; never call emergency services during routine tests. Safety release never gated by parent PIN. Clear only owned stores. No irreversible or indefinite lock.
- Avoid optional reruns: run checks relevant to touched components and required release gates; reuse exact-source evidence where valid, rerun impacted checks after changes. Don't skip mandatory safety tests. Do not loop reviews or fixes beyond assignment scope.
- End every report with completed changes, evidence, known gaps, required owner decisions, exact next recommended action, and clean/dirty git status. Distinguish proposed/documented/implemented/tested/release-ready.
