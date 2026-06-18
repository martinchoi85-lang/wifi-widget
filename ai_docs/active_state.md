# Active State - ParentFriendlyWiFiWidget

## 1. Current Progress
- Finished setting up Phase 1-1 base structure and components for Jetpack Glance and network connectivity tracking.
- Configured Gradle dependencies for Jetpack Glance.
- Implemented `WidgetUiState` enum (SAFE, WARNING).
- Implemented `NetworkStatusRepository` for observing and flow-streaming Wi-Fi connectivity changes via `ConnectivityManager.NetworkCallback` with `AppLogger` integration.
- Implemented basic skeleton structure of `ParentSafetyWidget` and `ParentSafetyWidgetReceiver` for Glance.
- Cleaned up obsolete stub files in network/widget directories.
- Registered `ParentSafetyWidgetReceiver` in `AndroidManifest.xml` and created widget provider metadata XML.
- Refactored `NetworkStatusRepository` to use `registerDefaultNetworkCallback` for reliable state tracking.
- Enhanced UI styling of `ParentSafetyWidget` with custom colors, larger bold text size (24sp), and error-free `ColorProvider`.
- Integrated full `AppLogger` debug logging across all repository callbacks, receiver actions, and widget rendering steps.
- Implemented the second widget option (Concept B: Floating Glow Circle) as `ParentCoinWidget` and `ParentCoinWidgetReceiver` without modifying the existing rectangular widget code.
- Registered the new coin widget in `AndroidManifest.xml` and defined `parent_coin_widget_info.xml`.
- Shared the same `NetworkStatusRepository` state stream for state-driven updates across both widgets.

## 2. Next Steps
- Implement a senior-friendly Wi-Fi selection UI when the user taps the widget.
- **UI/UX Specs (Target: 2-Touch Connection):**
  - Trigger an Android Bottom Sheet on widget click.
  - **Main View:** Display ONLY unencrypted, open public Wi-Fi networks with large, intuitive "Free Connect" buttons.
  - **Hidden View:** Collapse password-protected Wi-Fi networks inside an expandable accordion bottom layer labeled "🔒 Needs Child's Help".
- **Technical Task for Tomorrow:** Research and decide whether to fetch scanned Wi-Fi via `WifiManager` or leverage the system's `Settings.ACTION_WIFI_ADD_NETWORKS` panel (This will be documented in `ADR-002`).