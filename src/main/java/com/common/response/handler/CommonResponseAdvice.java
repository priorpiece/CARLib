package com.common.response.handler;

import com.common.response.annotation.CommonResponse;
import com.common.response.annotation.NoWrapping;
import com.common.response.dto.ApiResponse;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

/**
 * &#64;CommonResponse 어노테이션이 적용된 컨트롤러의 반환값을 자동으로 ApiResponse로 래핑
 *
 * <pre>
 * 래핑 조건:
 * - 클래스 또는 메서드에 &#64;CommonResponse가 있어야 함
 * - 메서드에 &#64;NoWrapping이 없어야 함
 * - 반환값이 이미 ApiResponse인 경우 이중 래핑하지 않음
 * </pre>
 */
@RestControllerAdvice
public class CommonResponseAdvice implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        if (returnType.hasMethodAnnotation(NoWrapping.class)) {
            return false;
        }

        boolean hasClassAnnotation = returnType.getDeclaringClass().isAnnotationPresent(CommonResponse.class);
        boolean hasMethodAnnotation = returnType.hasMethodAnnotation(CommonResponse.class);

        return hasClassAnnotation || hasMethodAnnotation;
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {
        if (body instanceof ApiResponse) {
            return body;
        }

        return ApiResponse.success(body);
    }
}