---
trigger: model_decision
description: Activate this rule automatically whenever the user requests creating, refactoring, debugging, or optimizing Android Jetpack Glance widgets, background state synchronization, network tracking, or AppWidgetProvider lifecycles.
---

## 1. 기본 원칙
* 본 프로젝트는 가독성과 명확성을 최우선으로 하며, Kotlin의 관용적 표현(Idiomatic Kotlin)을 준수한다.
* 모든 상태 관리 로직과 UI 바인딩 로직은 엄격히 분리한다.

## 2. AI Debugging Logger (Mandatory) ★최우선 지침
* 핵심 로직, 레포지토리, UseCase, 위젯 상태 업데이트 블록을 작성하거나 수정할 때, 주요 반환값과 상태 변경 지점마다 AI의 디버깅을 돕기 위해 반드시 `AppLogger`를 사용하여 로그를 남겨야 한다.
* **Logger 파일 경로:** `\app\src\main\java\com\choi\wifiwidget\util\AppLogger.kt`
* **Import 구문:** `import com.choi.wifiwidget.util.AppLogger`
* **로깅 컨벤션:** * 성공/정상 상태 변경 시: `AppLogger.d("의도한 동작 설명", data = 관련_객체_또는_상태)`
  * 예외/에러 발생 시: `AppLogger.e("에러 발생 문맥 설명", error = throwable)`

## 3. 주석(Comment) 작성 규칙
* **무분별한 주석 생성 금지:** 코드 자체로 의도가 드러나도록 네이밍에 집중한다.
* **5% 제한 원칙:** 주석은 전체 코드의 가장 복잡한 상위 5% 인스턴스(예: 백그라운드 콜백 동기화, 시스템 브로드캐스트 예외 처리 구문 등)에만 제한적으로 적용한다. 단순 UI 매핑, 로깅 코드 자체, 게터/세터성 코드에는 주석을 절대 달지 않는다.

## 4. 네이밍 컨벤션
* **UI State:** 부모님의 관점 언어를 반영하여 단순화한다. (예: `WiFiState.SAFE`, `WiFiState.WARNING`)
* **Widget Update:** 네트워크 변경 이벤트를 처리하는 함수는 `onNetworkChanged`와 같이 이벤트 기반으로 명확히 명명한다.

## 5. 리소스 관리
* 모든 문자열은 `strings.xml`에 하드코딩 없이 관리하며, 부모님이 읽기 쉬운 명확한 한국어(예: "와이파이 안심 연결됨", "데이터 요금 주의!")로 정의한다.

## 6. Jetpack Glance State Management & Recomposition Rules
* **No External State Pulling:** NEVER fetch dynamic or asynchronous status (e.g., repository calls, direct system service queries) synchronously inside the `provideGlance()` definition. This bypasses Glance's state tracking and triggers a critical Recomposition Skip, leaving the widget frozen.
* **Mandatory Native State Definition:** You MUST use `PreferencesGlanceStateDefinition` to manage the widget's internal UI state. The UI inside `provideGlance()` must solely depend on the injected framework `currentState` context.
* **State Push Architecture:** To refresh the UI from a background thread or a network callback:
  1. Catch the event in the repository/receiver.
  2. Write the new state directly into Glance's preferences using `updateAppWidgetState(context, glanceId)`.
  3. Immediately trigger the layout update using `GlanceAppWidget.update(context, glanceId)`.
* **Ban Anti-Patterns (Duct-Tape Fixes):** Do not attempt to solve delivery latency or synchronization issues by introducing arbitrary thread delays, WorkManager continuous polling, or redundant debounce logic unless explicitly instructed by the user. Rely strictly on native, unidirectional state-push mechanisms.