<!-- Parent: ../AI-CONTEXT.md -->

# resources

## 목적

애플리케이션 설정, 데이터베이스 스크립트, 뷰 템플릿 등 비코드 자원을 포함하는 디렉토리.

## 주요 파일

| 파일명 | 설명 |
| --- | --- |
| application.properties | Spring Boot 애플리케이션 설정 파일 |

## 하위 디렉토리

- `db/` - 데이터베이스 초기화 및 설정 관련 파일
- `templates/` - Mustache 뷰 템플릿 파일

## AI 작업 지침

- 새로운 설정이나 프로필이 필요한 경우 `application.properties`를 수정한다.
- 뷰를 추가할 때 `templates/` 하위에 도메인별로 디렉토리를 만들어 관리한다.

## 테스트

- `./gradlew test` (설정 및 리소스 로딩 확인 포함)
