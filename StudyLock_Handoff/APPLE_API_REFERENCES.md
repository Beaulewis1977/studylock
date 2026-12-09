# Apple API references and feasibility ledger
Reviewed 2026-11-23 against public Apple sources. No physical-device proof yet. Recheck against installed SDK and current docs before code. URLs below are primary sources, not citations to prior chat claims.

| Source | Confirmed documentation fact / implication |
|---|---|
| [Family Controls](https://developer.apple.com/documentation/familycontrols) | Authorization uses Apple framework; child mode requires guardian in Family Sharing. |
| [WWDC22 Screen Time API](https://developer.apple.com/videos/play/wwdc2022/110336/) | Individual mode introduced in iOS 16; implicit anti-deletion and iCloud sign-out protections do not apply to individual mode; named stores share between targets. |
| [Configure Family Controls](https://developer.apple.com/documentation/xcode/configuring-family-controls) | Configure capabilities for app and applicable extensions. |
| [Distribution entitlement](https://developer.apple.com/documentation/familycontrols/requesting-the-family-controls-entitlement) | Account holder requests distribution approval for app and each Screen Time extension. |
| [FamilyActivityPicker](https://developer.apple.com/documentation/familycontrols/familyactivitypicker) | Use system selection UI and opaque tokens; check SDK details. |
| [ManagedSettingsStore](https://developer.apple.com/documentation/managedsettings/managedsettingsstore) | Own settings may be cleared; OS determines effective state, not guaranteed by configured value alone. |
| [Application category shields](https://developer.apple.com/documentation/managedsettings/shieldsettings/applicationcategories-swift.property) | Category shielding with exceptions; app itself exempt from all-category policy; documented limits apply. |
| [ApplicationSettings](https://developer.apple.com/documentation/managedsettings/applicationsettings) | Installation/removal restrictions exist; exact behavior and side effects require testing. |
| [WebContent filter policy](https://developer.apple.com/documentation/managedsettings/webcontentsettings/filterpolicy) | Domain-based filtering including all-except policy; not general internet disconnect. |
| [DeviceActivitySchedule](https://developer.apple.com/documentation/deviceactivity/deviceactivityschedule) | Calendar-based schedule and repeat/next interval. |
| [Minimum interval](https://developer.apple.com/documentation/deviceactivity/deviceactivitycenter/monitoringerror/intervaltooshort) | Minimum monitoring interval 15 minutes. |
| [End callback](https://developer.apple.com/documentation/deviceactivity/deviceactivitymonitor/intervaldidend(for:)) | Callback is invoked on device use outside interval, or stopping ongoing monitoring; no exact idle wall-clock release guarantee. |
| [nextInterval](https://developer.apple.com/documentation/deviceactivity/deviceactivityschedule/nextinterval) | Calendar matching and wall-clock/timezone behavior need careful handling. |
| [ManagedSettingsUI](https://developer.apple.com/documentation/managedsettingsui) | Supported shield customization, subject to extension UI limits. |
| [Apple Communication Limits](https://support.apple.com/guide/iphone/choose-communicate-times-iph4df1c0dad/ios) | Native settings restrict communication; UI/version terminology changes; configure via Apple, not our app. |
| [Screen Time schedules](https://support.apple.com/guide/iphone/set-schedules-with-screen-time-iphb0c7313c9/ios) | Native downtime and always-allowed apps/contacts are separate controls. |
| [Emergency SOS](https://support.apple.com/guide/iphone/contact-emergency-services-iph3c99374c/ios) | Native emergency access and callback behavior; preserve both. |
| [App Review Guidelines](https://developer.apple.com/app-store/review/guidelines/) | Review requirements, child safety, privacy and accurate metadata. |
| [App Store business models](https://developer.apple.com/app-store/business-models/) | Upfront paid download is supported. |

## Feasibility status
**Documented, not device-proven:** family authorization, app/category shields, web domain policies, scheduled callbacks, paid distribution model, owned-store clearing.
**Requires spike:** Phone/SOS and medical app exceptions under strict policy; third-party browser/webview behavior; actual release latency on locked/idle/rebooted phone; child authorization anti-removal behavior; PIN and safe recovery; scheduled overlap and clock changes; short breaks; shield UI capabilities; distribution approval.
**Not established by public APIs reviewed:** dynamically setting native per-number call allowlist synchronized to arbitrary app timer; disabling all internet/cellular; locking entire OS; tamper-proof individual mode; exact idle-time background timer; guaranteed remote command delivery. Do not present these as supported. Recheck newer public SDKs without inventing APIs; if unavailable use explicit alternatives or stop for owner approval.
