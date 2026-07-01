# 🏛️ Project Structure & API Map

*Generated automatically on: 2026-07-01 22:47:06*

## 1. Directory & File Tree

```text
. (root: ParentFriendlyWiFiWidget)
├── ai_docs/
│   ├── ADR-001-Architecture-Decision.md
│   ├── ADR-002-Background-and-Connectivity-Strategy.md
│   ├── PRD.md
│   ├── active_state.md
│   ├── structure.md
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   ├── src/
│   │   ├── androidTest/
│   │   │   ├── java/
│   │   │   │   ├── com/
│   │   │   │   │   ├── choi/
│   │   │   │   │   │   ├── wifiwidget/
│   │   │   │   │   │   │   ├── ExampleInstrumentedTest.kt
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml
│   │   │   ├── ic_launcher-playstore.png
│   │   │   ├── java/
│   │   │   │   ├── com/
│   │   │   │   │   ├── choi/
│   │   │   │   │   │   ├── wifiwidget/
│   │   │   │   │   │   │   ├── MainActivity.kt
│   │   │   │   │   │   │   ├── WifiWidgetApplication.kt
│   │   │   │   │   │   │   ├── data/
│   │   │   │   │   │   │   │   ├── NetworkStatusRepository.kt
│   │   │   │   │   │   │   ├── model/
│   │   │   │   │   │   │   │   ├── WidgetUiState.kt
│   │   │   │   │   │   │   ├── service/
│   │   │   │   │   │   │   │   ├── NetworkMonitorService.kt
│   │   │   │   │   │   │   ├── ui/
│   │   │   │   │   │   │   │   ├── theme/
│   │   │   │   │   │   │   │   │   ├── Color.kt
│   │   │   │   │   │   │   │   │   ├── Theme.kt
│   │   │   │   │   │   │   │   │   ├── Type.kt
│   │   │   │   │   │   │   ├── util/
│   │   │   │   │   │   │   │   ├── AppLogger.kt
│   │   │   │   │   │   │   ├── widget/
│   │   │   │   │   │   │   │   ├── ParentCoinWidget.kt
│   │   │   │   │   │   │   │   ├── ParentCoinWidgetReceiver.kt
│   │   │   │   │   │   │   │   ├── ParentSafetyWidget1x1.kt
│   │   │   │   │   │   │   │   ├── ParentSafetyWidget1x1Receiver.kt
│   │   │   │   │   │   │   │   ├── ParentSafetyWidget2x2.kt
│   │   │   │   │   │   │   │   ├── ParentSafetyWidget2x2Receiver.kt
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   │   ├── bg_coin_safe.xml
│   │   │   │   │   ├── bg_coin_warning.xml
│   │   │   │   │   ├── bg_rounded_rect_safe.xml
│   │   │   │   │   ├── bg_rounded_rect_warning.xml
│   │   │   │   │   ├── ic_launcher_background.xml
│   │   │   │   │   ├── ic_launcher_foreground.xml
│   │   │   │   │   ├── ic_wifi.xml
│   │   │   │   ├── mipmap-anydpi-v26/
│   │   │   │   │   ├── ic_launcher.xml
│   │   │   │   │   ├── ic_launcher_round.xml
│   │   │   │   ├── mipmap-hdpi/
│   │   │   │   │   ├── ic_launcher.webp
│   │   │   │   │   ├── ic_launcher_foreground.webp
│   │   │   │   │   ├── ic_launcher_round.webp
│   │   │   │   ├── mipmap-mdpi/
│   │   │   │   │   ├── ic_launcher.webp
│   │   │   │   │   ├── ic_launcher_foreground.webp
│   │   │   │   │   ├── ic_launcher_round.webp
│   │   │   │   ├── mipmap-xhdpi/
│   │   │   │   │   ├── ic_launcher.webp
│   │   │   │   │   ├── ic_launcher_foreground.webp
│   │   │   │   │   ├── ic_launcher_round.webp
│   │   │   │   ├── mipmap-xxhdpi/
│   │   │   │   │   ├── ic_launcher.webp
│   │   │   │   │   ├── ic_launcher_foreground.webp
│   │   │   │   │   ├── ic_launcher_round.webp
│   │   │   │   ├── mipmap-xxxhdpi/
│   │   │   │   │   ├── ic_launcher.webp
│   │   │   │   │   ├── ic_launcher_foreground.webp
│   │   │   │   │   ├── ic_launcher_round.webp
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── ic_launcher_background.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   ├── themes.xml
│   │   │   │   ├── xml/
│   │   │   │   │   ├── backup_rules.xml
│   │   │   │   │   ├── data_extraction_rules.xml
│   │   │   │   │   ├── parent_coin_widget_info.xml
│   │   │   │   │   ├── parent_safety_widget_1x1_info.xml
│   │   │   │   │   ├── parent_safety_widget_2x2_info.xml
│   │   ├── test/
│   │   │   ├── java/
│   │   │   │   ├── com/
│   │   │   │   │   ├── choi/
│   │   │   │   │   │   ├── wifiwidget/
│   │   │   │   │   │   │   ├── ExampleUnitTest.kt
├── build.gradle.kts
├── settings.gradle.kts
```

## 2. Source Files & Function Lists

### 📄 `app/src/androidTest/java/com/choi/wifiwidget/ExampleInstrumentedTest.kt`
- `fun useAppContext()`

### 📄 `app/src/main/java/com/choi/wifiwidget/MainActivity.kt`
- `fun onCreate()`
- `fun checkAndRequestNotificationPermission()`
- `fun startNetworkMonitorService()`

### 📄 `app/src/main/java/com/choi/wifiwidget/WifiWidgetApplication.kt`
- `fun onCreate()`

### 📄 `app/src/main/java/com/choi/wifiwidget/data/NetworkStatusRepository.kt`
- `fun init()`
- `fun onAvailable()`
- `fun onLost()`
- `fun onCapabilitiesChanged()`
- `fun evaluateCurrentState()`
- `fun onNetworkChanged()`
- `fun pushStateToWidgets()`

### 📄 `app/src/main/java/com/choi/wifiwidget/service/NetworkMonitorService.kt`
- `fun onBind()`
- `fun onCreate()`
- `fun onStartCommand()`
- `fun createNotificationChannel()`

### 📄 `app/src/main/java/com/choi/wifiwidget/ui/theme/Theme.kt`
- `fun ParentFriendlyWiFiWidgetTheme()`

### 📄 `app/src/main/java/com/choi/wifiwidget/util/AppLogger.kt`
- `fun d()`
- `fun e()`

### 📄 `app/src/main/java/com/choi/wifiwidget/widget/ParentCoinWidget.kt`
- `fun provideGlance()`

### 📄 `app/src/main/java/com/choi/wifiwidget/widget/ParentCoinWidgetReceiver.kt`
- `fun onEnabled()`
- `fun onDisabled()`

### 📄 `app/src/main/java/com/choi/wifiwidget/widget/ParentSafetyWidget1x1.kt`
- `fun provideGlance()`

### 📄 `app/src/main/java/com/choi/wifiwidget/widget/ParentSafetyWidget1x1Receiver.kt`
- `fun onEnabled()`
- `fun onDisabled()`

### 📄 `app/src/main/java/com/choi/wifiwidget/widget/ParentSafetyWidget2x2.kt`
- `fun provideGlance()`

### 📄 `app/src/main/java/com/choi/wifiwidget/widget/ParentSafetyWidget2x2Receiver.kt`
- `fun onEnabled()`
- `fun onDisabled()`

### 📄 `app/src/test/java/com/choi/wifiwidget/ExampleUnitTest.kt`
- `fun addition_isCorrect()`
