package com.common.response.enums;

import org.springframework.http.HttpStatus;

/**
 * 비즈니스 에러 코드 인터페이스
 *
 * <p>도메인별로 별도 enum을 정의하여 BusinessException에 사용할 수 있습니다.
 *
 * <pre>
 * // 도메인별 에러 코드 예시
 * public enum UserErrorCode implements ErrorCode {
 *     USER_NOT_FOUND("U001", "사용자를 찾을 수 없습니다.", HttpStatus.NOT_FOUND);
 *
 *     private final String code;
 *     private final String message;
 *     private final HttpStatus httpStatus;
 *
 *     UserErrorCode(String code, String message, HttpStatus httpStatus) {
 *         this.code = code;
 *         this.message = message;
 *         this.httpStatus = httpStatus;
 *     }
 *
 *     public String getCode() { return code; }
 *     public String getMessage() { return message; }
 *     public HttpStatus getHttpStatus() { return httpStatus; }
 * }
 *
 * // 사용
 * throw new BusinessException(UserErrorCode.USER_NOT_FOUND);
 * </pre>
 */
public interface ErrorCode {

    String getCode();

    String getMessage();

    HttpStatus getHttpStatus();
}