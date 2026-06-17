package com.common.response.handler;

import com.common.response.dto.ApiResponse;
import com.common.response.dto.FieldError;
import com.common.response.enums.ResultCode;
import com.common.response.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.List;

/**
 * 전역 예외 처리 핸들러
 *
 * <p>모든 REST API 예외를 ApiResponse 형태로 통일하여 반환합니다.
 * 사용 프로젝트에서 @ComponentScan 또는 Spring Boot AutoConfiguration으로 등록 필요.
 *
 * <pre>
 * 스프링 부트 프로젝트에서 자동 등록:
 * spring.factories 또는 AutoConfiguration 설정 필요 (CommonResponseAutoConfiguration 참고)
 * </pre>
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // ============================== 비즈니스 예외 ==============================

    /**
     * 비즈니스 로직 예외 처리
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(BusinessException e) {
        log.warn("[BusinessException] code={}, message={}", e.getErrorCode().getCode(), e.getMessage());
        return ResponseEntity
                .status(e.getErrorCode().getHttpStatus())
                .body(ApiResponse.fail(e.getErrorCode(), e.getResponseMessage()));
    }

    // ============================== Validation 예외 ==============================

    /**
     * @Valid, @Validated 검증 실패 (RequestBody)
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e) {
        log.warn("[MethodArgumentNotValidException] {}", e.getMessage());
        List<FieldError> fieldErrors = FieldError.of(e.getBindingResult());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.fail(ResultCode.INVALID_INPUT, fieldErrors));
    }

    /**
     * @ModelAttribute 검증 실패
     */
    @ExceptionHandler(BindException.class)
    public ResponseEntity<ApiResponse<Void>> handleBindException(BindException e) {
        log.warn("[BindException] {}", e.getMessage());
        List<FieldError> fieldErrors = FieldError.of(e.getBindingResult());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.fail(ResultCode.INVALID_INPUT, fieldErrors));
    }

    // ============================== 파라미터/타입 예외 ==============================

    /**
     * 필수 파라미터 누락
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiResponse<Void>> handleMissingServletRequestParameter(
            MissingServletRequestParameterException e) {
        log.warn("[MissingServletRequestParameterException] param={}", e.getParameterName());
        String message = String.format("필수 파라미터 '%s'(이)가 누락되었습니다.", e.getParameterName());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.fail(ResultCode.MISSING_PARAMETER, message));
    }

    /**
     * 파라미터 타입 불일치
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Void>> handleMethodArgumentTypeMismatch(
            MethodArgumentTypeMismatchException e) {
        log.warn("[MethodArgumentTypeMismatchException] param={}, value={}", e.getName(), e.getValue());
        String message = String.format("파라미터 '%s'의 타입이 올바르지 않습니다.", e.getName());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.fail(ResultCode.INVALID_TYPE, message));
    }

    /**
     * 요청 본문 파싱 실패 (잘못된 JSON 등)
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleHttpMessageNotReadable(
            HttpMessageNotReadableException e) {
        log.warn("[HttpMessageNotReadableException] {}", e.getMessage());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.fail(ResultCode.BAD_REQUEST, "요청 본문을 읽을 수 없습니다."));
    }

    // ============================== HTTP 예외 ==============================

    /**
     * 지원하지 않는 HTTP 메서드
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiResponse<Void>> handleHttpRequestMethodNotSupported(
            HttpRequestMethodNotSupportedException e) {
        log.warn("[HttpRequestMethodNotSupportedException] method={}", e.getMethod());
        return ResponseEntity
                .status(HttpStatus.METHOD_NOT_ALLOWED)
                .body(ApiResponse.fail(ResultCode.METHOD_NOT_ALLOWED));
    }

    /**
     * 존재하지 않는 URL (404)
     * spring.mvc.throw-exception-if-no-handler-found=true 설정 필요
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNoHandlerFound(NoHandlerFoundException e) {
        log.warn("[NoHandlerFoundException] url={}", e.getRequestURL());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.fail(ResultCode.NOT_FOUND));
    }

    // ============================== 기타 예외 ==============================

    /**
     * 처리되지 않은 모든 예외 (최후 방어선)
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception e) {
        log.error("[UnhandledException] {}", e.getMessage(), e);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.fail(ResultCode.INTERNAL_SERVER_ERROR));
    }
}
