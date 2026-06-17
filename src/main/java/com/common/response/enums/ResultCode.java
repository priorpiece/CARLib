package com.common.response.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * 공통 응답 코드 Enum
 * 비즈니스 코드(code)와 HTTP 상태(httpStatus)를 함께 관리
 */
@Getter
@RequiredArgsConstructor
public enum ResultCode implements ErrorCode {

    // ========================== 성공 ==========================
    SUCCESS("0000", "성공", HttpStatus.OK),
    CREATED("0001", "생성 성공", HttpStatus.CREATED),
    NO_CONTENT("0002", "삭제 성공", HttpStatus.NO_CONTENT),

    // ========================== 클라이언트 오류 (4xx) ==========================
    BAD_REQUEST("4000", "잘못된 요청입니다.", HttpStatus.BAD_REQUEST),
    INVALID_INPUT("4001", "입력값이 유효하지 않습니다.", HttpStatus.BAD_REQUEST),
    MISSING_PARAMETER("4002", "필수 파라미터가 누락되었습니다.", HttpStatus.BAD_REQUEST),
    INVALID_TYPE("4003", "파라미터 타입이 올바르지 않습니다.", HttpStatus.BAD_REQUEST),

    UNAUTHORIZED("4010", "인증이 필요합니다.", HttpStatus.UNAUTHORIZED),
    INVALID_TOKEN("4011", "유효하지 않은 토큰입니다.", HttpStatus.UNAUTHORIZED),
    EXPIRED_TOKEN("4012", "만료된 토큰입니다.", HttpStatus.UNAUTHORIZED),

    FORBIDDEN("4030", "접근 권한이 없습니다.", HttpStatus.FORBIDDEN),

    NOT_FOUND("4040", "요청한 리소스를 찾을 수 없습니다.", HttpStatus.NOT_FOUND),

    METHOD_NOT_ALLOWED("4050", "허용되지 않는 HTTP 메서드입니다.", HttpStatus.METHOD_NOT_ALLOWED),

    CONFLICT("4090", "이미 존재하는 리소스입니다.", HttpStatus.CONFLICT),

    TOO_MANY_REQUESTS("4290", "요청이 너무 많습니다. 잠시 후 다시 시도해주세요.", HttpStatus.TOO_MANY_REQUESTS),

    // ========================== 서버 오류 (5xx) ==========================
    INTERNAL_SERVER_ERROR("5000", "서버 내부 오류가 발생했습니다.", HttpStatus.INTERNAL_SERVER_ERROR),
    SERVICE_UNAVAILABLE("5030", "서비스를 일시적으로 사용할 수 없습니다.", HttpStatus.SERVICE_UNAVAILABLE),
    DATABASE_ERROR("5001", "데이터베이스 오류가 발생했습니다.", HttpStatus.INTERNAL_SERVER_ERROR),
    EXTERNAL_API_ERROR("5002", "외부 API 호출 중 오류가 발생했습니다.", HttpStatus.INTERNAL_SERVER_ERROR);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;
}
