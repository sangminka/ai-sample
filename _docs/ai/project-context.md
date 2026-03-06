# PROJECT CONTEXT

## 1) 프로젝트 개요
- 프로젝트명: `demo`
- 목적: 게시글, 댓글, 사용자 도메인을 중심으로 구현하는 블로그 서비스 학습/구축 프로젝트
- 현재 상태: 기본 도메인 구조(Entity/Repository/Service/Controller)와 뷰 템플릿, 초기 데이터 시드가 구성된 초기 단계

## 2) 전체 아키텍처
### 아키텍처 스타일
- 도메인 기반 플랫 패키지 구조
- 계층 흐름: `Controller -> Service -> Repository -> DB`
- 렌더링: SSR(Mustache) 기반
- 영속성: Spring Data JPA + Hibernate

### 패키지 구조
- `com.example.demo._core.utils`
  - `Resp` 공통 응답 래퍼
- `com.example.demo.user`
  - `User`, `UserController`, `UserService`, `UserRepository`, `UserRequest`, `UserResponse`
- `com.example.demo.board`
  - `Board`, `BoardController`, `BoardService`, `BoardRepository`, `BoardRequest`, `BoardResponse`
- `com.example.demo.reply`
  - `Reply`, `ReplyController`, `ReplyService`, `ReplyRepository`, `ReplyRequest`, `ReplyResponse`

### 도메인 관계
- `User (1) - (N) Board`
- `User (1) - (N) Reply`
- `Board (1) - (N) Reply`
- 연관관계 fetch 전략: `LAZY`

## 3) 이 프로젝트는 블로그 만들기 프로젝트
- 핵심 도메인
  - 사용자(`User`): 회원 정보 관리
  - 게시글(`Board`): 글 작성/조회/수정/삭제 대상
  - 댓글(`Reply`): 게시글에 대한 의견/피드백
- 기대 사용자 흐름
  - 회원가입/로그인 -> 게시글 작성 -> 댓글 작성 -> 목록/상세 조회

## 4) 기술 스택
### Backend
- Java 21
- Spring Boot 4.0.3
- Spring Web MVC
- Spring Data JPA
- Hibernate

### View
- Mustache (`src/main/resources/templates`)

### Database
- H2 (in-memory)
- 초기 데이터: `src/main/resources/db/data.sql`

### Build / Tooling
- Gradle
- Lombok
- DevTools
- JUnit Platform 기반 테스트

## 5) 실행/설정 컨텍스트
- 기본 포트: `8080`
- OSIV: `false` (`spring.jpa.open-in-view=false`)
- Hibernate batch fetch size: `10`
- H2 Console 활성화: `spring.h2.console.enabled=true`
- 세션 타임아웃: `1m`
- 세션 추적 모드: `cookie`

## 6) 개발 규칙(프로젝트 내 합의)
- 도메인 기반 플랫 구조 유지 (레이어별 패키지 분리 금지)
- SSR Controller와 REST API Controller 분리
- REST는 `/api` 접두사 사용
- Service 레이어에서 DTO를 생성하고 Controller에 Entity를 직접 노출하지 않음
- 공통 응답 포맷은 `Resp<T>` 사용
- JPA 연관관계는 LAZY를 기본으로 유지

## 7) 다음 구현 우선순위 제안
1. 인증 기능 완성 (회원가입/로그인/로그아웃, 세션 연동)
2. 게시글 CRUD 및 목록/상세 페이지 완성
3. 댓글 CRUD 및 게시글 상세 연동
4. 검증/예외 처리 및 테스트 코드 보강
5. API Controller 분리(`*ApiController`)와 응답 표준화 정리

## 8) 문서 목적
이 문서는 팀/AI가 동일한 기준으로 프로젝트를 이해하고, 기능 추가 시 아키텍처와 규칙을 일관되게 유지하기 위한 기준 문서다.
