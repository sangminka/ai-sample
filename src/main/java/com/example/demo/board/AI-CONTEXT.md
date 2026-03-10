<!-- Parent: ../AI-CONTEXT.md -->

# board

## 목적

게시판 관련 도메인 및 비즈니스 로직을 처리하는 패키지.

## 주요 파일

| 파일명 | 설명 |
| --- | --- |
| Board.java | 게시글 엔티티 (id, title, content, user, ...) |
| BoardController.java | 게시글 관련 HTTP 요청 처리 |
| BoardRepository.java | DB 접근 인터페이스 |
| BoardService.java | 게시글 비즈니스 로직 처리 |
| BoardRequest.java | 클라이언트 요청 DTO |
| BoardResponse.java | 서버 응답 DTO |

## AI 작업 지침

- 게시글 관련 로직 변경 시 `BoardService`에서 처리한다.
- 뷰로 데이터를 넘길 때는 `BoardResponse` DTO를 사용한다.

## 테스트

- `./gradlew test`
