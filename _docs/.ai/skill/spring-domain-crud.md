# Skill: spring-domain-crud

## 목적
Spring Boot 프로젝트에서 `board`, `user` 패턴을 따라 도메인 CRUD 코드를 일관되게 생성/수정한다.

## 트리거
- 새 도메인 추가 요청
- controller/service/repository/dto/entity 보일러플레이트 생성 요청
- 기존 도메인 구조를 컨벤션에 맞게 정리 요청

## 입력
- 도메인 이름 (예: `Post`, `Comment`)
- 필요한 기능 (조회/등록/수정/삭제)

## 강제 규칙
- 패키지는 기능 단위로 분리한다.
- 파일 구조는 `<Domain>.java`, `<Domain>Controller.java`, `<Domain>Service.java`, `<Domain>Repository.java`, `<Domain>Request.java`, `<Domain>Response.java`를 기본으로 한다.
- Controller는 흐름만 담당하고 비즈니스 로직은 Service로 위임한다.
- Service는 클래스 레벨 `@Transactional(readOnly = true)`를 기본으로 하고, 쓰기 메서드만 메서드 레벨 `@Transactional`을 건다.
- Repository는 `JpaRepository<Entity, Integer>`를 상속한다.
- Entity는 `@NoArgsConstructor`, `@Data`, `@Builder`를 기본으로 하고 PK는 `IDENTITY` 전략을 사용한다.
- 연관관계는 기본 `LAZY`로 설정한다.
- 테이블명은 `*_tb` 규칙을 사용한다.
- Request/Response DTO는 내부 `static class`로 구성한다.

## DTO 네이밍
- Request: `Save`, `Update`, `Login`, `Join`처럼 행위 중심 이름 사용
- Response: `Min`, `Detail`처럼 데이터 범위 중심 이름 사용

## 출력 체크리스트
- import에 미사용 항목이 없는가
- Controller가 Entity를 직접 조작하지 않는가
- DTO 생성 책임이 Service에 있는가
- 도메인 파일 6종이 동일 패턴으로 정렬되어 있는가
