# 🏛️ Project Structure & API Map

*Generated automatically on: 2026-06-18 23:11:08*

## 1. Directory & File Tree

```text
. (root: ParentFriendlyWiFiWidget)
├── ai_docs/
│   ├── ADR-001-Architecture-Decision.md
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
│   │   │   ├── java/
│   │   │   │   ├── com/
│   │   │   │   │   ├── choi/
│   │   │   │   │   │   ├── wifiwidget/
│   │   │   │   │   │   │   ├── MainActivity.kt
│   │   │   │   │   │   │   ├── data/
│   │   │   │   │   │   │   │   ├── NetworkStatusRepository.kt
│   │   │   │   │   │   │   ├── model/
│   │   │   │   │   │   │   │   ├── WidgetUiState.kt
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
│   │   │   │   │   │   │   │   ├── ParentSafetyWidget.kt
│   │   │   │   │   │   │   │   ├── ParentSafetyWidgetReceiver.kt
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   │   ├── bg_coin_safe.xml
│   │   │   │   │   ├── bg_coin_warning.xml
│   │   │   │   │   ├── ic_launcher_background.xml
│   │   │   │   │   ├── ic_launcher_foreground.xml
│   │   │   │   ├── mipmap-anydpi-v26/
│   │   │   │   │   ├── ic_launcher.xml
│   │   │   │   │   ├── ic_launcher_round.xml
│   │   │   │   ├── mipmap-hdpi/
│   │   │   │   │   ├── ic_launcher.webp
│   │   │   │   │   ├── ic_launcher_round.webp
│   │   │   │   ├── mipmap-mdpi/
│   │   │   │   │   ├── ic_launcher.webp
│   │   │   │   │   ├── ic_launcher_round.webp
│   │   │   │   ├── mipmap-xhdpi/
│   │   │   │   │   ├── ic_launcher.webp
│   │   │   │   │   ├── ic_launcher_round.webp
│   │   │   │   ├── mipmap-xxhdpi/
│   │   │   │   │   ├── ic_launcher.webp
│   │   │   │   │   ├── ic_launcher_round.webp
│   │   │   │   ├── mipmap-xxxhdpi/
│   │   │   │   │   ├── ic_launcher.webp
│   │   │   │   │   ├── ic_launcher_round.webp
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   ├── themes.xml
│   │   │   │   ├── xml/
│   │   │   │   │   ├── backup_rules.xml
│   │   │   │   │   ├── data_extraction_rules.xml
│   │   │   │   │   ├── parent_coin_widget_info.xml
│   │   │   │   │   ├── parent_safety_widget_info.xml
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
- `fun Greeting()`
- `fun GreetingPreview()`

### 📄 `app/src/main/java/com/choi/wifiwidget/data/NetworkStatusRepository.kt`
- `fun observeNetworkStatus()`
- `fun onAvailable()`
- `fun onLost()`
- `fun onCapabilitiesChanged()`

### 📄 `app/src/main/java/com/choi/wifiwidget/ui/theme/Theme.kt`
- `fun ParentFriendlyWiFiWidgetTheme()`

### 📄 `app/src/main/java/com/choi/wifiwidget/util/AppLogger.kt`
- `fun d()`
- `fun e()`

### 📄 `app/src/main/java/com/choi/wifiwidget/widget/ParentCoinWidget.kt`
- `fun provideGlance()`

### 📄 `app/src/main/java/com/choi/wifiwidget/widget/ParentCoinWidgetReceiver.kt`
- `fun onEnabled()`
- `fun onUpdate()`
- `fun startObservingNetwork()`
- `fun onDisabled()`

### 📄 `app/src/main/java/com/choi/wifiwidget/widget/ParentSafetyWidget.kt`
- `fun provideGlance()`

### 📄 `app/src/main/java/com/choi/wifiwidget/widget/ParentSafetyWidgetReceiver.kt`
- `fun onEnabled()`
- `fun onUpdate()`
- `fun startObservingNetwork()`
- `fun onDisabled()`

### 📄 `app/src/test/java/com/choi/wifiwidget/ExampleUnitTest.kt`
- `fun addition_isCorrect()`
