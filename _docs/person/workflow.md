# 아이디(username) 중복체크 기능

## 개요

회원가입 시 username 입력 후 중복 여부를 Ajax로 확인하는 REST API

## 흐름

```
[사용자] → username 입력 → "중복확인" 버튼 클릭
   ↓
[JS/fetch] → GET /api/users/username-check?username=xxx
   ↓
[UserApiController] → userService.usernameCheck(username) 호출
   ↓
[UserService] → userRepository.findByUsername(username)
   ↓  존재하면 → 중복 (사용 불가)
   ↓  없으면   → 사용 가능
   ↓
[응답] → Resp.ok(true/false) 또는 Resp.fail(...)
```

## 작업 목록

### 1. UserApiController 생성

- 파일: `user/UserApiController.java`
- `@RequiredArgsConstructor` → `@RestController`
- 엔드포인트: `GET /api/users/username-check?username=xxx`
- 응답: `Resp.ok()`

### 2. UserService에 메서드 추가

- 메서드: `usernameCheck(String username)`
- `findByUsername()`으로 조회 → 존재 여부 반환
- 읽기 전용이므로 `@Transactional` 별도 선언 불필요 (클래스 레벨 readOnly 상속)

### 3. UserRepository

- `findByUsername(String username)` — 이미 존재함, 추가 작업 없음

### 4. 프론트 (Mustache + JS)

#### 4-1. 화면 구성

- 회원가입 폼에 username input, 중복확인 버튼, 결과 메시지 영역을 둔다.
- 결과 메시지 영역은 초기에는 비워둔다.

```html
<div class="form-group">
    <label for="username">아이디</label>
    <div style="display: flex; gap: 8px;">
        <input id="username" name="username" type="text" />
        <button id="btn-username-check" type="button">중복확인</button>
    </div>
    <small id="username-check-msg"></small>
</div>
```

#### 4-2. 동작 규칙

- 버튼 클릭 시 `checkUsername()` 실행
- 입력값이 비어있으면 API 호출하지 않고 안내 메시지 출력
- API 성공 시:
  - `available=true` -> "사용 가능한 아이디입니다"
  - `available=false` -> "이미 사용 중인 아이디입니다"
- API 실패 시:
  - 서버 메시지를 우선 표시
  - 메시지가 없으면 기본 에러 문구 표시
- username 값을 다시 수정하면 기존 중복확인 결과를 초기화

#### 4-3. JS 함수 예시

```html
<script>
    const usernameInput = document.getElementById("username");
    const checkBtn = document.getElementById("btn-username-check");
    const checkMsg = document.getElementById("username-check-msg");

    let usernameChecked = false;
    let usernameAvailable = false;

    checkBtn.addEventListener("click", checkUsername);
    usernameInput.addEventListener("input", onUsernameInput);

    function onUsernameInput() {
        usernameChecked = false;
        usernameAvailable = false;
        setCheckMessage("중복확인을 진행해주세요.", "gray");
    }

    async function checkUsername() {
        const username = usernameInput.value.trim();
        if (username.length === 0) {
            setCheckMessage("아이디를 입력해주세요.", "red");
            return;
        }

        try {
            const response = await fetch(`/api/users/username-check?username=${encodeURIComponent(username)}`);
            const data = await response.json();

            if (!response.ok) {
                setCheckMessage(data.msg || "중복확인 중 오류가 발생했습니다.", "red");
                usernameChecked = false;
                usernameAvailable = false;
                return;
            }

            const available = data.body.available;
            usernameChecked = true;
            usernameAvailable = available;

            if (available) {
                setCheckMessage("사용 가능한 아이디입니다.", "green");
                return;
            }

            setCheckMessage("이미 사용 중인 아이디입니다.", "red");
        } catch (e) {
            setCheckMessage("네트워크 오류가 발생했습니다.", "red");
            usernameChecked = false;
            usernameAvailable = false;
        }
    }

    function setCheckMessage(message, color) {
        checkMsg.textContent = message;
        checkMsg.style.color = color;
    }
</script>
```

#### 4-4. 가입 버튼과 연동

- 가입 요청 전 `usernameChecked && usernameAvailable` 확인
- false면 submit 막고 중복확인 안내 메시지 출력

```js
function validateBeforeSubmit() {
    if (!usernameChecked || !usernameAvailable) {
        setCheckMessage("아이디 중복확인을 완료해주세요.", "red");
        return false;
    }
    return true;
}
```

#### 4-5. 백엔드 응답 형식 맞춤 (프론트 연동용)

- 프론트 코드 기준 응답 body는 아래 형식을 사용한다.

```json
{
  "status": 200,
  "msg": "성공",
  "body": {
    "available": true
  }
}
```
