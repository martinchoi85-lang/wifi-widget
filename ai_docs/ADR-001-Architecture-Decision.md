# ADR 001: Jetpack Glance & ConnectivityManager 채택

## 1. 맥락 (Context)
기존의 `RemoteViews` 기반 안드로이드 위젯 개발은 XML 레이아웃 구조와 복잡한 보일러플레이트 코드가 필요하며, 상태 변경에 따른 UI 동기화 버그가 자주 발생함. 또한 백그라운드에서 네트워크를 효율적으로 감시하지 않으면 배터리 소모가 극심해짐.

## 2. 결정 (Decision)
* **UI 프레임워크:** **Jetpack Glance (최신 안정 버전)**를 채택한다. Compose 스타일의 선언형 UI를 홈 화면 위젯에 적용하여 코드 유지보수 효율을 극대화한다.
* **네트워크 감지 메커니즘:** `BroadcastReceiver`를 통한 상시 수신 방식은 최신 안드로이드 OS에서 제약이 많으므로, 백그라운드 서비스 및 **`ConnectivityManager.NetworkCallback`**의 실시간 스트림 시스템을 활용한다.

## 3. 결과 (Consequences)
* 낡은 XML 위젯 방식 대비 가독성이 대폭 향상되며 코드가 간결해짐.
* 시스템 이벤트 기반 갱신으로 배터리 소모를 완벽히 통제할 수 있음.