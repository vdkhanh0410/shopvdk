package com.shopvdk.common.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.time.Instant;
import java.util.List;

/**
 * Cấu trúc bọc phản hồi phân trang chuẩn (Pagination Envelope)
 * Tuân thủ thiết kế tại DES-02.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {

    @Builder.Default
    private boolean success = true;

    private String message;

    private PageData<T> data;

    @Builder.Default
    private Instant timestamp = Instant.now();

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PageData<T> {
        private List<T> items;
        private int page;
        private int size;
        private long totalElements;
        private int totalPages;
        private boolean isFirst;
        private boolean isLast;
        private boolean hasNext;
        private boolean hasPrevious;
    }

    public static <T> PageResponse<T> of(Page<T> springPage, String message) {
        PageData<T> pageData = PageData.<T>builder()
                .items(springPage.getContent())
                .page(springPage.getNumber())
                .size(springPage.getSize())
                .totalElements(springPage.getTotalElements())
                .totalPages(springPage.getTotalPages())
                .isFirst(springPage.isFirst())
                .isLast(springPage.isLast())
                .hasNext(springPage.hasNext())
                .hasPrevious(springPage.hasPrevious())
                .build();

        return PageResponse.<T>builder()
                .success(true)
                .message(message)
                .data(pageData)
                .timestamp(Instant.now())
                .build();
    }
}
