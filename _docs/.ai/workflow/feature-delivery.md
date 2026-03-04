# Workflow: feature-delivery

## 목적
요청 기능을 프로젝트 코드 컨벤션에 맞춰 구현하고 검증한다.

## Step 1. 스캔
- 관련 도메인 패키지 구조를 확인한다.
- 기존 Request/Response 패턴과 Service 트랜잭션 선언 방식을 확인한다.

## Step 2. 설계
- 추가/수정 파일 목록을 먼저 확정한다.
- 컨트롤러/서비스/리포지토리/DTO 책임 분리를 설계한다.

## Step 3. 구현
- Entity/DTO/Service/Controller 순서로 구현한다.
- 도메인 공통 규칙(테이블명, PK, LAZY, DTO 네이밍)을 적용한다.

## Step 4. 검증
- 컴파일 또는 실행으로 기본 동작을 확인한다.
- SQL init, DI, 트랜잭션 경계 같은 런타임 오류를 확인한다.

## Step 5. 보고
- 변경 파일 경로를 명시한다.
- 규칙 적용 결과와 남은 리스크를 짧게 기록한다.

## 빠른 점검표
- 도메인 파일 구조 일치
- Controller 얇게 유지
- Service readOnly 기본 + write 분리
- DTO 내부 static class 패턴 유지
- Repository JpaRepository 패턴 유지
