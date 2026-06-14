# AI CONTEXT HANDOVER: Phase 1-1 초기화 단계

## 1. 현재 상황 (Current Status)
* 개발 환경: Windows 11 / Android Studio 설치 완료.
* 프로젝트 상태: `Empty Activity` 템플릿으로 신규 생성된 직후의 상태.
* 구현 목표: 위젯 UI와 네트워크 상태를 연결하기 위한 백그라운드 감지 골격(Structure) 구축.

## 2. AI(Antigravity IDE) 가이드라인
* 너는 오직 코드 생성만 담당하며, 주석은 복잡한 동기화/콜백 로직(상위 5%)에만 제한적으로 작성한다.
* UI 템플릿은 생략하고 오직 홈 화면 위젯을 위한 `GlanceAppWidget`과 `GlanceAppWidgetReceiver` 구현에 집중한다.