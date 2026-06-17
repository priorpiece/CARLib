package com.common.response;

import com.common.response.dto.ApiResponse;
import com.common.response.dto.PageResponse;
import com.common.response.enums.ResultCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ApiResponseTest {

    @Test
    @DisplayName("성공 응답 - 데이터 없음")
    void success_no_data() {
        ApiResponse<Void> response = ApiResponse.success();

        assertThat(response.isSuccess()).isTrue();
        assertThat(response.getCode()).isEqualTo("0000");
        assertThat(response.getMessage()).isEqualTo("성공");
        assertThat(response.getData()).isNull();
        assertThat(response.getTimestamp()).isNotNull();
    }

    @Test
    @DisplayName("성공 응답 - 데이터 포함")
    void success_with_data() {
        String data = "테스트 데이터";
        ApiResponse<String> response = ApiResponse.success(data);

        assertThat(response.isSuccess()).isTrue();
        assertThat(response.getData()).isEqualTo(data);
    }

    @Test
    @DisplayName("실패 응답 - ResultCode 기반")
    void fail_with_result_code() {
        ApiResponse<Void> response = ApiResponse.fail(ResultCode.NOT_FOUND);

        assertThat(response.isSuccess()).isFalse();
        assertThat(response.getCode()).isEqualTo("4040");
        assertThat(response.getMessage()).isEqualTo("요청한 리소스를 찾을 수 없습니다.");
    }

    @Test
    @DisplayName("실패 응답 - 커스텀 메시지")
    void fail_with_custom_message() {
        ApiResponse<Void> response = ApiResponse.fail(ResultCode.NOT_FOUND, "사용자를 찾을 수 없습니다.");

        assertThat(response.isSuccess()).isFalse();
        assertThat(response.getCode()).isEqualTo("4040");
        assertThat(response.getMessage()).isEqualTo("사용자를 찾을 수 없습니다.");
    }

    @Test
    @DisplayName("페이징 응답 생성")
    void page_response() {
        List<String> content = List.of("item1", "item2", "item3");
        PageResponse<String> page = PageResponse.of(content, 0, 10, 3, 1);

        assertThat(page.getContent()).hasSize(3);
        assertThat(page.isFirst()).isTrue();
        assertThat(page.isLast()).isTrue();
        assertThat(page.isEmpty()).isFalse();
        assertThat(page.getTotalElements()).isEqualTo(3);
    }
}
