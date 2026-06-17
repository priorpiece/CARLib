package com.common.response;

import com.common.response.handler.CommonResponseAdvice;
import com.common.response.handler.GlobalExceptionHandler;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * 공통 응답 라이브러리 자동 설정
 *
 * <p>Spring Boot AutoConfiguration을 통해 자동으로 빈을 등록합니다.
 * META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports 에 등록 필요.
 *
 * <p>수동 등록 시:
 * <pre>
 * &#64;Import(CommonResponseAutoConfiguration.class)
 * </pre>
 */
@AutoConfiguration
public class CommonResponseAutoConfiguration {
    @Bean
    public GlobalExceptionHandler globalExceptionHandler() {
        return new GlobalExceptionHandler();
    }

    @Bean
    public CommonResponseAdvice commonResponseAdvice() {
        return new CommonResponseAdvice();
    }
}
