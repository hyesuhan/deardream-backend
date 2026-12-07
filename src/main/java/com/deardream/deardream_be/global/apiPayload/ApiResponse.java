package com.deardream.deardream_be.global.apiPayload;

import com.deardream.deardream_be.global.apiPayload.code.BaseCode;
import com.deardream.deardream_be.global.apiPayload.code.status.SuccessStatus;
import com.deardream.deardream_be.global.filter.TraceIdFilter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.slf4j.MDC;

@Getter
@AllArgsConstructor
@JsonPropertyOrder({
        "isSuccess",
        "code",
        "message",
        "traceId",
        "result"
})
public class ApiResponse<T> {

    @JsonProperty("isSuccess")
    private final Boolean isSuccess;
    private final String code;
    private final String message;
    private final String traceId;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T result;

    protected static String currentTraceId() {
        return MDC.get(TraceIdFilter.TRACE_ID_MDC_KEY);
    }

    // 성공한 경우 응답 생성
    public static <T> ApiResponse<T> onSuccess(T result){
        return new ApiResponse<>(true, SuccessStatus._OK.getCode() , SuccessStatus._OK.getMessage(), currentTraceId(), result);
    }

    public static <T> ApiResponse<T> of(BaseCode code, T result){
        return new ApiResponse<>(true, code.getReasonHttpStatus().getCode() , code.getReasonHttpStatus().getMessage(), currentTraceId(), result);
    }
}
