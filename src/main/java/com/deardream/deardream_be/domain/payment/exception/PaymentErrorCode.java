package com.deardream.deardream_be.domain.payment.exception;

import com.deardream.deardream_be.global.apiPayload.code.BaseErrorCode;
import com.deardream.deardream_be.global.apiPayload.code.errorDto.ReasonDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@RequiredArgsConstructor
public enum PaymentErrorCode implements BaseErrorCode {
    _PAYMENT_APPROVE_FAILED(HttpStatus.BAD_REQUEST, "P001", "결제 승인에 실패하였습니다."),
    _INVALID_PAYMENT_REQUEST(HttpStatus.BAD_REQUEST, "P002", "유효하지 않은 결제 요청입니다."),
    _PAYMENT_ALREADY_COMPLETED(HttpStatus.BAD_REQUEST, "P003", "이미 완료된 결제입니다."),
    _PAYMENT_CANCELLED(HttpStatus.BAD_REQUEST, "P004", "결제가 취소되었습니다."),
    _PAYMENT_REQUEST_FAILED(HttpStatus.BAD_REQUEST, "P005", "결제 요청에 실패하였습니다."),
    _PAYMENT_ALREADY_APPROVED(HttpStatus.BAD_REQUEST, "P006", "이미 승인된 결제입니다."),
    _PAYMENT_PERIOD_EXPIRED(HttpStatus.BAD_REQUEST, "P007", "결제 기간이 만료되었습니다."),
    _PAYMENT_ALREADY_CANCELLED(HttpStatus.BAD_REQUEST, "P008", "이미 취소된 결제입니다."),
    _SUBSCRIPTION_EXPIRED(HttpStatus.BAD_REQUEST, "P009", "구독이 만료되었습니다. 새로운 구독을 시작해주세요."),
    _SUBSCRIPTION_IS_NOT_ACTIVE(HttpStatus.BAD_REQUEST, "P010", "구독이 활성화되지 않았습니다. 구독을 시작해주세요."),
    _SUBSCRIPTION_IS_ALREADY_ACTIVE(HttpStatus.BAD_REQUEST, "P011", "구독이 이미 활성화되어 있습니다. 구독 상태를 확인해주세요."),
    ;

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
    @Override
    public ReasonDTO getReason() {
        return ReasonDTO.builder()
                .code(code)
                .message(message)
                .build();
    }

    @Override
    public ReasonDTO getReasonHttpStatus() {
        return ReasonDTO.builder()
                .code(code)
                .message(message)
                .httpStatus(httpStatus)
                .build();
    }
}
