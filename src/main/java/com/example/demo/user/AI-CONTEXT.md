<!-- Parent: ../AI-CONTEXT.md -->

# user

## 목적

사용자 관련 도메인 및 인증/인가와 비즈니스 로직을 처리하는 패키지.

## 주요 파일

| 파일명 | 설명 |
| --- | --- |
| User.java | 사용자 엔티티 (id, username, password, email, ...) |
| UserController.java | 사용자 관련 HTTP 요청 처리 |
| UserRepository.java | DB 접근 인터페이스 |
| UserService.java | 사용자 비즈니스 로직 처리 |
| UserRequest.java | 클라이언트 요청 DTO |
| UserResponse.java | 서버 응답 DTO |

## AI 작업 지침

- 회원 가입 및 로그인 로직은 `UserService`에서 처리한다.
- 비밀번호 암호화 및 세션 관리에 유의한다.

## 테스트

- `./gradlew test`
