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
  - Replaced the single 가변 `ParentSafetyWidget` with two explicit sizes: `ParentSafetyWidget1x1` and `ParentSafetyWidget2x2`.
  - Added new vector resource `ic_wifi.xml` (white colored Wi-Fi) and background drawable shapes with modern rounded corners.
  - Implemented background color mapping: Safe state maps to Pastel Green (`#A5D6A7`), Warning state maps to Light Gray (`#E0E0E0`).
  - Set the 2x2 widget's text below the Wi-Fi icon dynamically: "무료 인터넷" for Safe / "유료 인터넷" for Warning.
  - Refactored `ParentCoinWidget` to have a transparent widget background with a central 60dp circle (Safe: Pastel Green / Warning: Light Gray) enclosing the white Wi-Fi icon.
  - Declared separate receivers (`ParentSafetyWidget1x1Receiver`, `ParentSafetyWidget2x2Receiver`, `ParentCoinWidgetReceiver`) to support independent listings in the Android home widget provider menu.

## 2. Next Steps
- Implement a senior-friendly Wi-Fi selection UI when the user taps the widget.
- **UI/UX Specs (Target: 2-Touch Connection):**
  - Trigger an Android Bottom Sheet on widget click.
  - **Main View:** Display ONLY unencrypted, open public Wi-Fi networks with large, intuitive "Free Connect" buttons.
  - **Hidden View:** Collapse password-protected Wi-Fi networks inside an expandable accordion bottom layer labeled "🔒 Needs Child's Help".
- **Technical Task:** Research and decide whether to fetch scanned Wi-Fi via `WifiManager` or leverage the system's `Settings.ACTION_WIFI_ADD_NETWORKS` panel (This will be documented in `ADR-002`).