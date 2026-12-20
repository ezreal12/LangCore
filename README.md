# LangCore

Ollama HTTP API를 호출해 생성 결과를 화면에 표시하는 Android(Kotlin) 앱입니다.

Last updated: 2026-12-20

## 주요 기능

- **Ollama API 클라이언트**: `OllamaApiService`가 `/api/generate`, `/api/chat`, `/api/create`, `/api/tags`, `/api/show`, `/api/copy`, `/api/delete`, `/api/pull`, `/api/push`, `/api/embed`, `/api/ps`, `/api/version` 엔드포인트 호출 함수를 제공합니다.
- **HTTP 통신**: `NetworkClient`가 OkHttp 기반 GET/POST JSON 요청을 처리합니다. 연결·읽기·쓰기 타임아웃은 각각 240초입니다.
- **샘플 호출 화면**: 앱 시작 시 `MainActivity`가 `generateCompletion`을 `model = "llama3:latest"`, `prompt = "Why is the sky blue?"`, `stream = false`로 한 번 호출하고, 응답 또는 오류를 `textViewResult`와 Toast로 표시합니다.
- **디버그 로그 UI**: `DEBUG_MODE`가 `true`일 때 호출 응답과 오류 메시지를 화면 하단 `ScrollView`의 `textViewDebug`에 누적 표시합니다.

## 사용법

1. Android Studio에서 이 저장소를 엽니다.
2. `OllamaApiService.kt`의 `BASE_URL` (현재 `http://125.246.247.248:11434`)을 사용할 Ollama 서버 주소로 맞춥니다.
3. 앱을 실행하면 시작 시 샘플 `generateCompletion` 요청이 전송되고 결과가 화면에 표시됩니다.

프로젝트에 Gradle wrapper(`gradlew`, `gradlew.bat`)가 포함되어 있습니다. 테스트용 기본 테스트 소스는 `app/src/test`와 `app/src/androidTest`에 있습니다.

## 저장소 구조

```text
LangCore/
├── app/
│   ├── build.gradle                     # 앱 모듈 설정 (compileSdk 35, minSdk 30, targetSdk 34)
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml      # INTERNET 권한, usesCleartextTraffic=true
│       │   ├── java/com/siusiu/langcore/
│       │   │   ├── MainActivity.kt      # 샘플 Ollama 호출 및 결과/디버그 UI
│       │   │   ├── NetworkClient.kt     # OkHttp GET/POST 클라이언트
│       │   │   ├── OllamaApiService.kt  # Ollama REST 엔드포인트 래퍼
│       │   │   └── memo.txt             # 모델 부재 시 404 관련 메모
│       │   └── res/                     # 레이아웃, 리소스, 테마
│       ├── test/                        # 단위 테스트 예제
│       └── androidTest/                 # 인스트루먼트 테스트 예제
├── gradle/
│   ├── libs.versions.toml               # AGP 8.5.0, Kotlin 1.9.0 등 버전 정의
│   └── wrapper/                         # Gradle wrapper
├── build.gradle
├── settings.gradle                      # rootProject.name = "LangCore", include ':app'
└── gradle.properties
```

## 요구사항 및 주의사항

- Android 빌드 환경: `compileSdk 35`, `buildToolsVersion '35.0.0'`, `minSdk 30`, `targetSdk 34`, `ndkVersion '28.0.12433566 rc1'`, Java 1.8 호환.
- 주요 의존성: OkHttp `4.11.0`, AndroidX(`core-ktx 1.15.0`, `appcompat 1.6.1`, `activity 1.9.3`, `constraintlayout 2.1.4`), Material `1.10.0`.
- `BASE_URL`은 `OllamaApiService.kt`에 하드코딩되어 있으며 HTTP 평문 주소입니다. `AndroidManifest.xml`에 `android:usesCleartextTraffic="true"`가 설정되어 있습니다.
- `NetworkClient`는 HTTP 응답이 성공이 아니면 `Network Error: <코드>` 예외를 던지며, `MainActivity`가 이를 받아 오류 메시지를 표시합니다.
- `memo.txt`에 따르면 모델이 없는 경우 API가 404를 반환하는 동작에 대한 메모가 있습니다.
