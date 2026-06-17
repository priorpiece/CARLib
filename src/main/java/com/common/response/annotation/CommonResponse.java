package com.common.response.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 컨트롤러 반환값을 자동으로 ApiResponse로 래핑하는 어노테이션
 *
 * <p>클래스 레벨에 적용하면 모든 메서드에 적용되고,
 * 메서드 레벨에 적용하면 해당 메서드만 적용됩니다.
 *
 * <pre>
 * &#64;CommonResponse
 * &#64;RestController
 * public class UserController {
 *
 *     &#64;GetMapping("/users/{id}")
 *     public UserDto getUser(@PathVariable Long id) {
 *         return userService.findById(id); // 자동으로 ApiResponse.success(data) 래핑
 *     }
 * }
 * </pre>
 *
 * @see NoWrapping
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface CommonResponse {
}