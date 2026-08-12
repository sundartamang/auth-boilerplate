package com.auth_boilerplate.common;

import org.springframework.http.ResponseEntity;

/**
 * Utility class for building standardized API responses.
 */
public final class ResponseBuilder {

    private ResponseBuilder() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Builds a ResponseEntity from a BaseResponse.
     *
     * @param response the API response
     * @param <T> type of the response data
     * @return ResponseEntity containing the response
     */
    public static <T> ResponseEntity<BaseResponse<T>> build(
            BaseResponse<T> response
    ) {
        return ResponseEntity
                .status(response.getCode())
                .body(response);
    }

    /**
     * Builds a ResponseEntity from an ErrorResponse.
     *
     * @param response the error response
     * @param <T> type of the error data
     * @return ResponseEntity containing the error response
     */
    public static <T> ResponseEntity<ErrorResponse<T>> buildError(
            ErrorResponse<T> response
    ) {
        return ResponseEntity
                .status(response.getCode())
                .body(response);
    }
}