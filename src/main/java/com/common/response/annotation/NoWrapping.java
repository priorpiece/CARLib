package com.common.response.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * ApiResponse 자동 래핑을 제외하는 어노테이션
 *
 * <p>&#64;CommonResponse가 클래스 레벨에 적용된 경우,
 * 특정 메서드만 래핑에서 제외할 때 사용합니다.
 *
 * <pre>
 * &#64;CommonResponse
 * &#64;RestController
 * public class UserController {
 *
 *     &#64;GetMapping("/users/{id}")
 *     public UserDto getUser(@PathVariable Long id) {
 *         return userService.findById(id); // ApiResponse로 래핑됨
 *     }
 *
 *     &#64;NoWrapping
 *     &#64;GetMapping("/health")
 *     public String health() {
 *         return "OK"; // 래핑 없이 그대로 반환
 *     }
 * }
 * </pre>
 *
 * @see CommonResponse
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface NoWrapping {
}