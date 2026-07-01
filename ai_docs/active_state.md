# Active State - ParentFriendlyWiFiWidget

## 1. Current Progress
- Finished setting up Phase 1-1 base structure and components for Jetpack Glance and network connectivity tracking.
- Configured Gradle dependencies for Jetpack Glance.
- Implemented `WidgetUiState` enum (SAFE, WARNING).
- Implemented `NetworkStatusRepository` for observing and flow-streaming Wi-Fi connectivity changes via `ConnectivityManager.NetworkCallback` with `AppLogger` integration.
- Registered widget receivers in `AndroidManifest.xml` and created widget provider metadata XMLs.
- Refactored `NetworkStatusRepository` to use `registerDefaultNetworkCallback` for reliable state tracking.
- Integrated full `AppLogger` debug logging across all repository callbacks, receiver actions, and widget rendering steps.
- **Phase 1-2 Widget Optimization & Multi-Size Support [Completed]**:
  - Replaced the single variable `ParentSafetyWidget` with two explicit sizes: `ParentSafetyWidget1x1` and `ParentSafetyWidget2x2`.
  - Added new vector resource `ic_wifi.xml` (white colored Wi-Fi) and background drawable shapes with modern rounded corners.
  - Implemented background color mapping: Safe state maps to Pastel Green (`#A5D6A7`), Warning state maps to Light Gray (`#E0E0E0`).
  - Set the 2x2 widget's text below the Wi-Fi icon dynamically: "무료 인터넷" for Safe / "유료 인터넷" for Warning.
  - Refactored `ParentCoinWidget` to have a transparent widget background with a central 60dp circle (Safe: Pastel Green / Warning: Light Gray) enclosing the white Wi-Fi icon.
  - Declared separate receivers (`ParentSafetyWidget1x1Receiver`, `ParentSafetyWidget2x2Receiver`, `ParentCoinWidgetReceiver`) to support independent listings in the Android home widget provider menu.
- **Glance Preferences Push Architecture Refactoring [Completed]**:
  - Refactored the state synchronization logic from "Direct Pull" inside `provideGlance` to a clean "Glance Preferences Push" architecture.
  - `NetworkStatusRepository.kt`: Immediate preferences state write followed by `widget.update(context, glanceId)`.
  - `ParentSafetyWidget1x1.kt`, `ParentSafetyWidget2x2.kt`, `ParentCoinWidget.kt`: Render UI declaratively based on `currentState<Preferences>()`.
- **Phase 1-3 Foreground Service Integration [Completed]**:
  - Implemented `NetworkMonitorService` as a Foreground Service with `START_STICKY` to prevent the OS from killing the background network tracking.
  - Set up a warm and parent-friendly notification message: "무료 인터넷(와이파이) 작동 중" / "지금은 인터넷 무료!".
  - Configured permissions (`FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_SPECIAL_USE`, `POST_NOTIFICATIONS`) and declared the service with FGS type `specialUse` in `AndroidManifest.xml`.
  - Reworked `MainActivity.kt` into a zero-touch setup: requests permission on startup, starts the service immediately upon approval, and displays a simplified setup completion screen.
  - Added service startup attempt in `WifiWidgetApplication.kt` with a try-catch block for background start restriction handling.
  - Customised launcher app name to "부모님 와이파이 도우미" in `strings.xml`.
  - Resolved build compiler issues by fixing the position of XML declarations in `ic_launcher_background.xml`, `ic_launcher.xml`, and `ic_launcher_round.xml`.

## 2. Next Steps
- Perform build and real-device testing to verify immediate UI updates upon Wi-Fi toggling (requires JAVA_HOME setup or manual compilation check).
- Verify initial widget rendering state when first added to the home screen.
- Test robustness under process termination: verify that the application restarts, `WifiWidgetApplication.onCreate()` runs, and the foreground service resumes.
- **Phase 2: Senior-Friendly Wi-Fi Selection UI**:
  - Trigger an Android Bottom Sheet on widget click.
  - **Main View:** Display ONLY unencrypted, open public Wi-Fi networks with large, intuitive "Free Connect" buttons.
  - **Hidden View:** Collapse password-protected Wi-Fi networks inside an expandable accordion bottom layer labeled "🔒 Needs Child's Help".
  - **Technical Task:** Research and decide whether to fetch scanned Wi-Fi via `WifiManager` or leverage the system's `Settings.ACTION_WIFI_ADD_NETWORKS` panel (document in `ADR-002`).