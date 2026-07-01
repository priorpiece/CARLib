package com.common.response;

import com.common.response.dto.CursorResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CursorResponseTest {

    @Test
    @DisplayName("직접 값 입력으로 생성")
    void of_direct_values() {
        List<String> content = List.of("item1", "item2");

        CursorResponse<String> response = CursorResponse.of(content, "2", true);

        assertThat(response.getContent()).containsExactly("item1", "item2");
        assertThat(response.getNextCursor()).isEqualTo("2");
        assertThat(response.isHasNext()).isTrue();
    }

    @Test
    @DisplayName("size + 1 조회 결과 - 다음 페이지 존재")
    void of_fetched_hasNext_true() {
        List<Integer> fetched = List.of(1, 2, 3);

        CursorResponse<Integer> response = CursorResponse.of(fetched, 2, i -> String.valueOf(i));

        assertThat(response.getContent()).containsExactly(1, 2);
        assertThat(response.getNextCursor()).isEqualTo("2");
        assertThat(response.isHasNext()).isTrue();
    }

    @Test
    @DisplayName("size + 1 조회 결과 - 다음 페이지 없음")
    void of_fetched_hasNext_false() {
        List<Integer> fetched = List.of(1, 2);

        CursorResponse<Integer> response = CursorResponse.of(fetched, 2, i -> String.valueOf(i));

        assertThat(response.getContent()).containsExactly(1, 2);
        assertThat(response.getNextCursor()).isNull();
        assertThat(response.isHasNext()).isFalse();
    }
}