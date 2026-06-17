package com.common.response.dto;

import com.common.response.enums.ErrorCode;
import com.common.response.enums.ResultCode;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * REST API 공통 응답 DTO
 *
 * <pre>
 * 성공 응답 예시:
 * {
 *   "success": true,
 *   "code": "0000",
 *   "message": "성공",
 *   "data": { ... },
 *   "timestamp": "2024-01-01T12:00:00"
 * }
 *
 * 실패 응답 예시:
 * {
 *   "success": false,
 *   "code": "4000",
 *   "message": "잘못된 요청입니다.",
 *   "errors": [ ... ],
 *   "timestamp": "2024-01-01T12:00:00"
 * }
 * </pre>
 *
 * @param <T> 응답 데이터 타입
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private boolean success;
    private String code;
    private String message;
    private T data;
    private Object errors;
    private LocalDateTime timestamp;

    // ============================== 생성자 ==============================

    private ApiResponse(boolean success, String code, String message, T data, Object errors) {
        this.success = success;
        this.code = code;
        this.message = message;
        this.data = data;
        this.errors = errors;
        this.timestamp = LocalDateTime.now();
    }

    // ============================== 성공 응답 ==============================

    /**
     * 데이터 없는 성공 응답 (200 OK)
     */
    public static <T> ApiResponse<T> success() {
        return new ApiResponse<>(true, ResultCode.SUCCESS.getCode(),
                ResultCode.SUCCESS.getMessage(), null, null);
    }

    /**
     * 데이터 포함 성공 응답 (200 OK)
     */
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, ResultCode.SUCCESS.getCode(),
                ResultCode.SUCCESS.getMessage(), data, null);
    }

    /**
     * 커스텀 메시지와 데이터 포함 성공 응답
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, ResultCode.SUCCESS.getCode(), message, data, null);
    }

    /**
     * ErrorCode 기반 성공 응답
     */
    public static <T> ApiResponse<T> success(ErrorCode errorCode, T data) {
        return new ApiResponse<>(true, errorCode.getCode(), errorCode.getMessage(), data, null);
    }

    /**
     * 생성 성공 응답 (201 Created)
     */
    public static <T> ApiResponse<T> created(T data) {
        return new ApiResponse<>(true, ResultCode.CREATED.getCode(),
                ResultCode.CREATED.getMessage(), data, null);
    }

    // ============================== 실패 응답 ==============================

    /**
     * ErrorCode 기반 실패 응답
     */
    public static <T> ApiResponse<T> fail(ErrorCode errorCode) {
        return new ApiResponse<>(false, errorCode.getCode(),
                errorCode.getMessage(), null, null);
    }

    /**
     * ErrorCode + 커스텀 메시지 실패 응답
     */
    public static <T> ApiResponse<T> fail(ErrorCode errorCode, String message) {
        return new ApiResponse<>(false, errorCode.getCode(), message, null, null);
    }

    /**
     * ErrorCode + 에러 상세 정보 포함 실패 응답
     */
    public static <T> ApiResponse<T> fail(ErrorCode errorCode, Object errors) {
        return new ApiResponse<>(false, errorCode.getCode(),
                errorCode.getMessage(), null, errors);
    }

    /**
     * ErrorCode + 커스텀 메시지 + 에러 상세 정보 포함 실패 응답
     */
    public static <T> ApiResponse<T> fail(ErrorCode errorCode, String message, Object errors) {
        return new ApiResponse<>(false, errorCode.getCode(), message, null, errors);
    }

    /**
     * 커스텀 코드/메시지 실패 응답 (ResultCode에 없는 경우)
     */
    public static <T> ApiResponse<T> fail(String code, String message) {
        return new ApiResponse<>(false, code, message, null, null);
    }
}
