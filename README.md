# Common Response Library

REST API 공통 응답 처리 라이브러리입니다.

## 프로젝트 구조

```
com.common.response
├── CommonResponseAutoConfiguration.java  # Spring Boot 자동 설정
├── annotation
│   ├── CommonResponse.java               # 자동 ApiResponse 래핑 어노테이션
│   └── NoWrapping.java                   # 래핑 제외 어노테이션
├── dto
│   ├── ApiResponse.java                  # 공통 응답 DTO
│   ├── CursorResponse.java               # 커서 기반 페이징 응답 DTO
│   ├── FieldError.java                   # Validation 에러 DTO
│   └── PageResponse.java                 # 페이징 응답 DTO
├── enums
│   └── ResultCode.java                   # 공통 응답 코드 Enum
├── exception
│   └── BusinessException.java            # 비즈니스 예외
├── handler
│   ├── CommonResponseAdvice.java         # @CommonResponse 처리 Advice
│   └── GlobalExceptionHandler.java       # 전역 예외 핸들러
└── util
    └── ResponseEntityUtil.java           # ResponseEntity 생성 유틸
```

---

## 빌드

```bash
./gradlew build       # 컴파일 + 테스트 + JAR
./gradlew test        # 테스트만
./gradlew jar         # JAR만
```

---

## 설치 방법

### 1. JitPack 저장소 추가

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}
```

또는 `build.gradle.kts`에:
```kotlin
repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}
```

### 2. 의존성 추가

```kotlin
// build.gradle.kts
dependencies {
    implementation("com.github.priorpiece:CARLib:1.0.0")
}
```

```groovy
// build.gradle
dependencies {
    implementation 'com.github.priorpiece:CARLib:1.0.0'
}
```

### Maven을 사용하는 경우
```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.priorpiece</groupId>
    <artifactId>CARLib</artifactId>
    <version>1.0.0</version>
</dependency>
```

### 2. Spring Boot AutoConfiguration
Spring Boot 3.x 기준 자동 등록됩니다.
(META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports)

수동 등록이 필요한 경우:
```java
@Import(CommonResponseAutoConfiguration.class)
@SpringBootApplication
public class YourApplication { ... }
```

---

## 응답 형식

### 성공 응답
```json
{
  "success": true,
  "code": "0000",
  "message": "성공",
  "data": { ... },
  "timestamp": "2024-01-01T12:00:00"
}
```

### 실패 응답 (Validation)
```json
{
  "success": false,
  "code": "4001",
  "message": "입력값이 유효하지 않습니다.",
  "errors": [
    {
      "field": "email",
      "rejectedValue": "invalid",
      "reason": "올바른 이메일 형식이 아닙니다."
    }
  ],
  "timestamp": "2024-01-01T12:00:00"
}
```

### 페이징 응답
```json
{
  "success": true,
  "code": "0000",
  "message": "성공",
  "data": {
    "content": [...],
    "page": 0,
    "size": 20,
    "totalElements": 100,
    "totalPages": 5,
    "first": true,
    "last": false,
    "empty": false
  },
  "timestamp": "2024-01-01T12:00:00"
}
```

### 커서 기반 페이징 응답
```json
{
  "success": true,
  "code": "0000",
  "message": "성공",
  "data": {
    "content": [...],
    "nextCursor": "123",
    "hasNext": true
  },
  "timestamp": "2024-01-01T12:00:00"
}
```

---

## 사용 예시

### 1. @CommonResponse - 자동 래핑

`@CommonResponse`를 컨트롤러에 붙이면 반환값이 자동으로 `ApiResponse.success(data)`로 래핑됩니다.
`@NoWrapping`으로 특정 메서드만 제외할 수 있습니다.

```java
@CommonResponse  // 모든 메서드의 반환값을 ApiResponse로 자동 래핑
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // 반환값이 자동으로 ApiResponse.success(UserDto)로 래핑됨
    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }

    // 이미 ApiResponse를 반환하면 이중 래핑하지 않음
    @PostMapping
    public ApiResponse<UserDto> createUser(@Valid @RequestBody CreateUserRequest request) {
        return ApiResponse.created(userService.createUser(request));
    }

    // @NoWrapping: 래핑 없이 원본 그대로 반환
    @NoWrapping
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
```

메서드 레벨에만 적용하는 것도 가능합니다:
```java
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @CommonResponse  // 이 메서드만 자동 래핑
    @GetMapping("/{id}")
    public OrderDto getOrder(@PathVariable Long id) {
        return orderService.findById(id);
    }
}
```

### 2. Controller - ResponseEntityUtil 사용

```java
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // ResponseEntityUtil 사용
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDto>> getUser(@PathVariable Long id) {
        UserDto user = userService.getUser(id);
        return ResponseEntityUtil.ok(user);
    }

    // ApiResponse 직접 사용
    @PostMapping
    public ResponseEntity<ApiResponse<UserDto>> createUser(@Valid @RequestBody CreateUserRequest request) {
        UserDto user = userService.createUser(request);
        return ResponseEntityUtil.created(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntityUtil.noContent();
    }

    // 페이징
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<UserDto>>> getUsers(Pageable pageable) {
        Page<UserDto> page = userService.getUsers(pageable);
        return ResponseEntityUtil.page(PageResponse.of(page));
    }

    // 커서 기반 페이징
    @GetMapping("/cursor")
    public ResponseEntity<ApiResponse<CursorResponse<UserDto>>> getUsersByCursor(
            @RequestParam(required = false) Long cursor,
            @RequestParam(defaultValue = "20") int size) {
        // size + 1개를 조회해서 다음 페이지 존재 여부를 판단
        List<UserDto> fetched = userService.findByCursor(cursor, size + 1);
        CursorResponse<UserDto> response = CursorResponse.of(fetched, size, u -> String.valueOf(u.getId()));
        return ResponseEntityUtil.cursor(response);
    }
}
```

### 3. Service - BusinessException 발생

```java
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserDto getUser(Long id) {
        return userRepository.findById(id)
                .map(UserDto::from)
                .orElseThrow(() -> new BusinessException(ResultCode.NOT_FOUND, "사용자를 찾을 수 없습니다."));
    }

    public UserDto createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException(ResultCode.CONFLICT, "이미 사용 중인 이메일입니다.");
        }
        // ...
    }
}
```

### 4. 도메인별 커스텀 에러 코드 정의

`ErrorCode` 인터페이스를 구현하면 도메인마다 독립적인 에러 코드 enum을 만들 수 있습니다.
`BusinessException`, `ResponseEntityUtil`, `ApiResponse` 모두 `ErrorCode` 타입을 받으므로 추가 설정 없이 그대로 사용됩니다.

```java
// 1. 도메인별 ErrorCode 구현
@Getter
@RequiredArgsConstructor
public enum UserErrorCode implements ErrorCode {

    USER_NOT_FOUND("U001", "사용자를 찾을 수 없습니다.", HttpStatus.NOT_FOUND),
    DUPLICATE_EMAIL("U002", "이미 사용 중인 이메일입니다.", HttpStatus.CONFLICT),
    INVALID_PASSWORD("U003", "비밀번호가 올바르지 않습니다.", HttpStatus.UNAUTHORIZED);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;
}

@Getter
@RequiredArgsConstructor
public enum OrderErrorCode implements ErrorCode {

    ORDER_NOT_FOUND("O001", "주문을 찾을 수 없습니다.", HttpStatus.NOT_FOUND),
    ALREADY_CANCELLED("O002", "이미 취소된 주문입니다.", HttpStatus.CONFLICT);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;
}
```

```java
// 2. 서비스에서 사용 — ResultCode와 동일한 방식
@Service
public class UserService {

    public UserDto getUser(Long id) {
        return userRepository.findById(id)
                .map(UserDto::from)
                .orElseThrow(() -> new BusinessException(UserErrorCode.USER_NOT_FOUND));
    }

    public void createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException(UserErrorCode.DUPLICATE_EMAIL);
        }
    }
}
```

```java
// 3. 컨트롤러에서 직접 사용도 가능
return ResponseEntityUtil.fail(OrderErrorCode.ORDER_NOT_FOUND);
```

### 5. GlobalExceptionHandler 확장

```java
@RestControllerAdvice
public class AppExceptionHandler extends GlobalExceptionHandler {

    // BusinessException은 라이브러리에서 이미 처리됨
    // 추가 예외 타입이 있을 때만 상속해서 핸들러 추가
    @ExceptionHandler(CustomAppException.class)
    public ResponseEntity<ApiResponse<Void>> handleCustom(CustomAppException e) {
        return ResponseEntityUtil.fail(e.getErrorCode(), e.getMessage());
    }
}
```

---

## ResultCode 목록

| Code | 설명              | HTTP Status |
|------|-----------------|-------------|
| 0000 | 성공              | 200         |
| 0001 | 생성 성공           | 201         |
| 4000 | 잘못된 요청          | 400         |
| 4001 | 입력값 유효하지 않음     | 400         |
| 4002 | 필수 파라미터 누락      | 400         |
| 4003 | 파라미터 타입 불일치     | 400         |
| 4010 | 인증 필요           | 401         |
| 4011 | 유효하지 않은 토큰      | 401         |
| 4012 | 만료된 토큰          | 401         |
| 4030 | 접근 권한 없음        | 403         |
| 4040 | 리소스 없음          | 404         |
| 4050 | 허용되지 않는 HTTP 메서드 | 405         |
| 4090 | 이미 존재하는 리소스     | 409         |
| 4290 | 요청 횟수 초과        | 429         |
| 5000 | 서버 내부 오류        | 500         |
| 5001 | DB 오류           | 500         |
| 5002 | 외부 API 오류       | 500         |
| 5030 | 서비스 이용 불가       | 503         |
