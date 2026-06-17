package com.common.response.dto;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Validation 에러 상세 DTO
 * BindingResult 또는 ConstraintViolation 기반으로 생성
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(staticName = "of")
public class FieldError {

    private String field;
    private Object rejectedValue;
    private String reason;

    /**
     * Spring BindingResult로부터 FieldError 리스트 생성
     */
    public static List<FieldError> of(org.springframework.validation.BindingResult bindingResult) {
        return bindingResult.getFieldErrors()
                .stream()
                .map(error -> FieldError.of(
                        error.getField(),
                        error.getRejectedValue(),
                        error.getDefaultMessage()
                ))
                .collect(Collectors.toList());
    }

}
