# 아이디 중복확인 기능 구현 보고서

## 1. 이번에 한 일 한눈에 보기

회원가입할 때 아이디가 이미 있는지 버튼 한 번으로 확인하는 기능을 만들었습니다.

- 회원가입 페이지 주소 추가: `GET /users/join`
- 중복확인 API 추가: `GET /api/users/username-check?username=...`
- 서비스 로직 추가: DB에서 같은 아이디가 있는지 조회
- 프론트(JavaScript) 추가: 버튼 클릭 시 API 호출 후 메시지 출력
- 가입 전 검증 추가: 중복확인 안 했으면 제출 막기

---

## 2. 왜 이 기능이 필요한가

기존에는 사용자가 아이디를 입력해도, "가입하기"를 눌러보기 전에는 중복 여부를 알기 어려웠습니다.  
이번 기능으로 사용자는 미리 확인할 수 있어 입력 실수를 줄이고 가입 흐름이 편해집니다.

---

## 3. 실제 동작 흐름

1. 사용자가 아이디를 입력하고 `중복확인` 버튼을 누릅니다.
2. 화면의 JS가 `/api/users/username-check`를 호출합니다.
3. 서버는 `user_tb`에서 같은 username이 있는지 찾습니다.
4. 있으면 `true`(중복), 없으면 `false`(사용 가능)로 응답합니다.
5. 화면에서 결과 메시지를 바로 보여줍니다.
6. 아이디를 다시 수정하면, 이전 확인 결과는 자동으로 초기화됩니다.

---

## 4. 변경한 파일

- `src/main/java/com/example/demo/user/UserApiController.java` (신규)
- `src/main/java/com/example/demo/user/UserService.java` (수정)
- `src/main/java/com/example/demo/user/UserController.java` (수정)
- `src/main/resources/templates/user/join.mustache` (신규)

---

## 5. 응답 형식(중요)

이번 구현에서는 응답 `body`를 `boolean`으로 사용했습니다.

- `body = true`  -> 이미 존재하는 아이디(중복)
- `body = false` -> 사용 가능한 아이디

예시:

```json
{
  "status": 200,
  "msg": "성공",
  "body": true
}
```

---

## 6. 어려운 기술 쉽게 설명

### Ajax(fetch)

페이지를 새로고침하지 않고 서버와 통신하는 방식입니다.  
중복확인 버튼을 눌렀을 때 화면이 안 바뀌고 결과만 바로 뜨는 이유가 이 방식입니다.

### async/await

서버 응답이 올 때까지 기다리는 코드를 읽기 쉽게 쓰는 문법입니다.  
`then()`을 여러 번 연결하는 방식보다 흐름을 이해하기 쉽습니다.

### REST API

화면(프론트)과 서버(백엔드)가 URL로 약속된 방식으로 데이터를 주고받는 통로입니다.  
이번 API는 "아이디 중복인지 물어보는 전용 통로"입니다.

### Resp 래퍼

응답을 `{status, msg, body}` 모양으로 통일하는 공통 포맷입니다.  
프론트 입장에서 응답 처리 규칙이 일정해져 코드가 단순해집니다.

### SSR 라우트

브라우저가 URL을 요청하면 서버가 HTML(템플릿)을 만들어서 보내주는 방식입니다.  
`/users/join`으로 접속하면 서버가 `user/join.mustache`를 렌더링해서 보여줍니다.

---

## 7. 검증 결과

- 실행: `.\gradlew test`
- 결과: 성공(Exit code 0)

---

## 8. 다음에 개선하면 좋은 점

1. 아이디 길이/허용문자(영문, 숫자, `_`) 검증 추가
2. 중복확인 후 일정 시간 내에만 유효하도록 정책 추가
3. 가입 API와 연결해 실제 회원가입까지 완성
