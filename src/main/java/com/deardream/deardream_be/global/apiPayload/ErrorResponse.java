package com.deardream.deardream_be.global.apiPayload;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;

@Getter
@JsonPropertyOrder({
        "isSuccess",
        "code",
        "message",
        "traceId",
        "path",
        "result"
})
public class ErrorResponse<T> extends ApiResponse<T> {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private final String path;

    private ErrorResponse(String code, String message, T result, String path) {
        super(false, code, message, currentTraceId(), result);
        this.path = path;
    }

    public static <T> ErrorResponse<T> of(String code, String message, T result, String path) {
        return new ErrorResponse<>(code, message, result, path);
    }
}
