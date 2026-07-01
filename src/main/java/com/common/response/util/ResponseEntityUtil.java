package com.common.response.util;

import com.common.response.dto.ApiResponse;
import com.common.response.dto.CursorResponse;
import com.common.response.dto.PageResponse;
import com.common.response.enums.ErrorCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * ResponseEntity 생성 유틸리티
 * Controller에서 간결하게 응답을 반환하도록 지원
 *
 * <pre>
 * 사용 예시:
 * return ResponseEntityUtil.ok(userDto);
 * return ResponseEntityUtil.created(userDto);
 * return ResponseEntityUtil.fail(ResultCode.NOT_FOUND);   // ResultCode implements ErrorCode
 * return ResponseEntityUtil.fail(UserErrorCode.USER_NOT_FOUND); // 도메인 코드도 가능
 * return ResponseEntityUtil.page(pageResponse);
 * return ResponseEntityUtil.cursor(cursorResponse);
 * </pre>
 */
public class ResponseEntityUtil {

    private ResponseEntityUtil() {}

    // ============================== 성공 응답 ==============================

    /**
     * 200 OK - 데이터 없음
     */
    public static <T> ResponseEntity<ApiResponse<T>> ok() {
        return ResponseEntity.ok(ApiResponse.success());
    }

    /**
     * 200 OK - 데이터 포함
     */
    public static <T> ResponseEntity<ApiResponse<T>> ok(T data) {
        return ResponseEntity.ok(ApiResponse.success(data));
    }

    /**
     * 200 OK - 커스텀 메시지 + 데이터
     */
    public static <T> ResponseEntity<ApiResponse<T>> ok(String message, T data) {
        return ResponseEntity.ok(ApiResponse.success(message, data));
    }

    /**
     * 201 Created
     */
    public static <T> ResponseEntity<ApiResponse<T>> created(T data) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.created(data));
    }

    /**
     * 204 No Content
     */
    public static <T> ResponseEntity<ApiResponse<T>> noContent() {
        return ResponseEntity.noContent().build();
    }

    /**
     * 200 OK - 페이징 응답
     */
    public static <T> ResponseEntity<ApiResponse<PageResponse<T>>> page(PageResponse<T> pageResponse) {
        return ResponseEntity.ok(ApiResponse.success(pageResponse));
    }

    /**
     * 200 OK - 커서 기반 페이징 응답
     */
    public static <T> ResponseEntity<ApiResponse<CursorResponse<T>>> cursor(CursorResponse<T> cursorResponse) {
        return ResponseEntity.ok(ApiResponse.success(cursorResponse));
    }

    // ============================== 실패 응답 ==============================

    /**
     * ErrorCode 기반 실패 응답
     */
    public static <T> ResponseEntity<ApiResponse<T>> fail(ErrorCode errorCode) {
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(ApiResponse.fail(errorCode));
    }

    /**
     * ErrorCode + 커스텀 메시지 실패 응답
     */
    public static <T> ResponseEntity<ApiResponse<T>> fail(ErrorCode errorCode, String message) {
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(ApiResponse.fail(errorCode, message));
    }

    /**
     * ErrorCode + 에러 상세 실패 응답
     */
    public static <T> ResponseEntity<ApiResponse<T>> fail(ErrorCode errorCode, Object errors) {
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(ApiResponse.fail(errorCode, errors));
    }
}
