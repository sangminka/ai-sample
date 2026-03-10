# demo

## 목적

Spring Boot 4.0.3 기반의 게시판(Board), 댓글(Reply), 사용자(User) 기능을 포함한 데모 프로젝트.

## 주요 파일

| 파일명 | 설명 |
| --- | --- |
| build.gradle | 프로젝트 의존성 및 빌드 설정 |
| settings.gradle | 프로젝트 이름 및 모듈 설정 |
| README.md | 프로젝트 개요 및 컨텍스트 정보 |
| AI-GUIDE.md | AI 워크플로우 및 스킬 가이드 |
| GEMINI.md | AI 에이전트 Mandate 설정 |

## 하위 디렉토리

- `.ai/` - AI 에이전트, 규칙, 스킬 정의
- `.person/` - 개인 규칙, 태스크, 워크플로우 정의
- `src/` - 애플리케이션 소스 코드 및 리소스
- `gradle/` - Gradle 래퍼 및 설정 파일

## AI 작업 지침

- `AI-GUIDE.md`에 정의된 워크플로우와 스킬을 우선적으로 참조한다.
- `.ai/rules/common-rule.md`의 컨벤션을 준수한다.
- 스프링 부트 4.0 및 Java 21 문법을 사용한다.

## 테스트

- `./gradlew test` 실행

## 의존성

- 내부: 없음
- 외부: Spring Boot Starter (Data JPA, Mustache, WebMVC), H2 Database, Lombok
