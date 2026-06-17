package com.common.response.exception;

import com.common.response.enums.ErrorCode;
import lombok.Getter;

/**
 * 비즈니스 로직 예외
 * 서비스 레이어에서 비즈니스 규칙 위반 시 사용
 *
 * <pre>
 * 사용 예시:
 * throw new BusinessException(ResultCode.NOT_FOUND);
 * throw new BusinessException(UserErrorCode.USER_NOT_FOUND);
 * throw new BusinessException(ResultCode.NOT_FOUND, "사용자를 찾을 수 없습니다.");
 * </pre>
 */
@Getter
public class BusinessException extends RuntimeException {

    private final ErrorCode errorCode;
    private final String customMessage;

    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
        this.customMessage = null;
    }

    public BusinessException(ErrorCode errorCode, String customMessage) {
        super(customMessage);
        this.errorCode = errorCode;
        this.customMessage = customMessage;
    }

    public BusinessException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.getMessage(), cause);
        this.errorCode = errorCode;
        this.customMessage = null;
    }

    /**
     * 실제 반환할 메시지 (커스텀 메시지 우선)
     */
    public String getResponseMessage() {
        return customMessage != null ? customMessage : errorCode.getMessage();
    }
}
