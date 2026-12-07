package com.deardream.deardream_be.domain.institution.exception;

import com.deardream.deardream_be.global.apiPayload.code.BaseErrorCode;
import com.deardream.deardream_be.global.apiPayload.code.errorDto.ReasonDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum InstitutionErrorCode implements BaseErrorCode {
    _INSTITUTION_ALREADY_EXISTS(HttpStatus.BAD_REQUEST, "400", "이미 해당 기관이 존재합니다."),
    _INSTITUTION_INFO_MISMATCH(HttpStatus.BAD_REQUEST, "400", "해당 기관이 존재하지 않습니다. 기관명과 기관 전화번호를 다시 확인해주세요."),
    _INSTITUTION_NOT_FOUND(HttpStatus.NOT_FOUND, "404", "코드에 해당하는 기관을 찾을 수 없습니다."),
    _INVALID_INSTITUTION_CODE(HttpStatus.BAD_REQUEST, "400", "유효하지 않은 기관 코드입니다."),
    _INSTITUTION_CODE_ALREADY_EXISTS(HttpStatus.BAD_REQUEST, "400", "이미 존재하는 기관 코드입니다."),
    ;

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

    @Override
    public ReasonDTO getReason() {
        return ReasonDTO.builder()
                .message(message)
                .code(code)
                .isSuccess(false)
                .build();
    }

    @Override
    public ReasonDTO getReasonHttpStatus() {
        return ReasonDTO.builder()
                .message(message)
                .code(code)
                .isSuccess(false)
                .httpStatus(httpStatus)
                .build();
    }
}
