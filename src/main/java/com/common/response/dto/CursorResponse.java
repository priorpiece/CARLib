package com.common.response.dto;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.function.Function;

/**
 * 커서 기반 페이징 응답 공통 DTO
 *
 * <pre>
 * 응답 예시:
 * {
 *   "content": [...],
 *   "nextCursor": "123",
 *   "hasNext": true
 * }
 * </pre>
 *
 * @param <T> 페이지 내 데이터 타입
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CursorResponse<T> {

    private List<T> content;
    private String nextCursor;
    private boolean hasNext;

    private CursorResponse(List<T> content, String nextCursor, boolean hasNext) {
        this.content = content;
        this.nextCursor = nextCursor;
        this.hasNext = hasNext;
    }

    /**
     * 직접 값 입력으로 생성
     */
    public static <T> CursorResponse<T> of(List<T> content, String nextCursor, boolean hasNext) {
        return new CursorResponse<>(content, nextCursor, hasNext);
    }

    /**
     * size + 1 조회 결과로부터 생성
     * 리포지토리에서 요청 size보다 1개 더 많이 조회했다는 것을 전제로,
     * 초과분 존재 여부로 hasNext를 판단하고 초과분은 잘라낸다.
     *
     * @param fetched        size + 1개까지 조회된 원본 리스트
     * @param size           실제 요청한 페이지 크기
     * @param cursorExtractor 다음 커서 값을 추출하는 함수 (예: 마지막 항목의 ID)
     */
    public static <T> CursorResponse<T> of(List<T> fetched, int size, Function<T, String> cursorExtractor) {
        boolean hasNext = fetched.size() > size;
        List<T> content = hasNext ? fetched.subList(0, size) : fetched;
        String nextCursor = hasNext ? cursorExtractor.apply(content.get(content.size() - 1)) : null;
        return new CursorResponse<>(content, nextCursor, hasNext);
    }
}
