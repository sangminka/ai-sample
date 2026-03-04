# Code Convention

## 1. Package Structure
- 기능 단위 패키지로 분리한다. 예: `board`, `user`.
- 각 기능 패키지는 아래 파일 구성을 기본으로 한다.
  - `Entity`: `<Domain>.java` (예: `Board`, `User`)
  - `Controller`: `<Domain>Controller.java`
  - `Service`: `<Domain>Service.java`
  - `Repository`: `<Domain>Repository.java`
  - `Request DTO`: `<Domain>Request.java`
  - `Response DTO`: `<Domain>Response.java`

## 2. Class/Bean Naming
- 클래스명은 역할이 드러나도록 `<Domain><Role>` 패턴을 사용한다.
- 스프링 빈은 생성자 주입을 기본으로 하며 `@RequiredArgsConstructor`를 사용한다.

## 3. Controller Rules
- `@Controller`를 사용하고, 비즈니스 로직은 Service로 위임한다.
- `HttpSession`은 컨트롤러에서 주입받아 사용한다.
- 컨트롤러는 요청/응답 흐름만 담당하고, 도메인 처리 로직을 직접 구현하지 않는다.

## 4. Service Rules
- Service 클래스는 `@Service` + `@Transactional(readOnly = true)`를 기본으로 선언한다.
- 변경(쓰기) 트랜잭션이 필요한 메서드에만 별도로 `@Transactional`을 선언한다.
- DTO 생성은 Service에서 수행하고 Controller에는 DTO만 전달한다.

## 5. Repository Rules
- `JpaRepository<Entity, PK>`를 상속한다.
- 쿼리 메서드는 도메인 의미가 드러나는 이름으로 작성한다.
  - 예: `findByUsername(String username)`

## 6. Entity Rules
- 테이블명은 `*_tb` 규칙을 따른다. 예: `user_tb`, `board_tb`.
- PK는 `Integer id` + `@Id` + `@GeneratedValue(strategy = GenerationType.IDENTITY)`를 사용한다.
- 생성 시간은 `LocalDateTime createdAt` + `@CreationTimestamp`를 사용한다.
- 연관관계는 기본 `LAZY` 로딩을 사용한다.
- 엔티티는 `@NoArgsConstructor`, `@Data`, `@Builder` 조합을 기본으로 한다.

## 7. DTO Rules
- 요청 DTO는 `<Domain>Request` 내부 정적 클래스(`Save`, `Join`, `Login` 등)로 정의한다.
- 응답 DTO는 `<Domain>Response` 내부 정적 클래스(`Min`, `Detail` 등)로 정의한다.
- DTO 이름은 데이터 범위를 의미하게 작성한다.
  - `Min`: 최소 정보
  - `Detail`: 상세 정보

## 8. Common Style
- import는 사용하지 않는 항목을 남기지 않는다.
- 주석은 "왜 필요한지"를 설명하는 규칙성 주석만 간결하게 작성한다.
- 규칙 충돌 시 일관성을 우선하며, 기존 패키지(`board`, `user`) 패턴을 따른다.
