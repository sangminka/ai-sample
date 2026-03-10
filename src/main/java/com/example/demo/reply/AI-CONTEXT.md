<!-- Parent: ../AI-CONTEXT.md -->

# reply

## 목적

댓글 관련 도메인 및 비즈니스 로직을 처리하는 패키지.

## 주요 파일

| 파일명 | 설명 |
| --- | --- |
| Reply.java | 댓글 엔티티 (id, comment, user, board, ...) |
| ReplyController.java | 댓글 관련 HTTP 요청 처리 |
| ReplyRepository.java | DB 접근 인터페이스 |
| ReplyService.java | 댓글 비즈니스 로직 처리 |
| ReplyRequest.java | 클라이언트 요청 DTO |
| ReplyResponse.java | 서버 응답 DTO |

## AI 작업 지침

- 댓글 생성/삭제 로직은 `ReplyService`에서 처리한다.
- 게시글과의 연관 관계 처리에 유의한다.

## 테스트

- `./gradlew test`
