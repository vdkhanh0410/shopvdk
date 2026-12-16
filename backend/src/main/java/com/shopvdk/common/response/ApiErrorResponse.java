package com.shopvdk.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

/**
 * Cấu trúc thông báo lỗi chuẩn RFC 7807 (Problem Details)
 * Tuân thủ thiết kế tại DES-02.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiErrorResponse {

    @Builder.Default
    private boolean success = false;

    private int status;

    private String errorCode;

    private String message;

    private String path;

    @Builder.Default
    private Instant timestamp = Instant.now();

    private List<ValidationErrorDetail> errors;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ValidationErrorDetail {
        private String field;
        private Object rejectedValue;
        private String reason;
    }
}
