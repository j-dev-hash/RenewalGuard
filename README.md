# RenewalGuard Android UI Demo

Production-style Android-first UI for a premium Life Admin Autopilot app built with Jetpack Compose + Material 3.

## What is included

- 22 end-to-end mobile screens (splash, onboarding, auth, setup, dashboard, lists, calendar, vault, pricing, profile, empty/error states)
- Premium component system:
  - `RenewalCard`
  - `PriorityBadge`
  - `TimelineCard`
  - `EmptyState`
  - `AppTopBar`
  - `SectionHeader`
  - `PrimaryButton`
  - `QuickActionCard`
- Bottom navigation:
  - Home
  - Calendar
  - Add
  - Alerts
  - Vault
- UK sample data:
  - Car insurance renews in 18 days
  - Broadband renews in 42 days
  - Visa renewal in 8 months
  - Estimated avoidable cost: £420

## Main files

- `app/src/main/java/com/example/renewalguard/MainActivity.kt`
- `app/src/main/java/com/example/renewalguard/RenewalGuardApp.kt`
- `app/src/main/java/com/example/renewalguard/ui/theme/Color.kt`
- `app/src/main/java/com/example/renewalguard/ui/theme/Theme.kt`
- `app/src/main/java/com/example/renewalguard/ui/theme/Type.kt`

## Run locally

```powershell
Set-Location "C:\Users\Akkina\AndroidStudioProjects\RenewalGuard"
.\gradlew.bat :app:assembleDebug
```

## Test locally

```powershell
Set-Location "C:\Users\Akkina\AndroidStudioProjects\RenewalGuard"
.\gradlew.bat :app:testDebugUnitTest
```

