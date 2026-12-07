package com.deardream.deardream_be.domain.family.exception;

import com.deardream.deardream_be.global.apiPayload.code.BaseErrorCode;
import com.deardream.deardream_be.global.apiPayload.code.errorDto.ReasonDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum FamilyErrorCode implements BaseErrorCode {
    _FAMILY_NOT_FOUND(HttpStatus.BAD_REQUEST, "400", "해당 가족을 찾을 수 없습니다."),
    _FAMILY_ALREADY_REGISTERED(HttpStatus.BAD_REQUEST, "400", "이미 가족이 등록되어 있습니다. 가족 정보 수정을 해주세요."),
    _INVALID_INVITE_LINK(HttpStatus.BAD_REQUEST, "400", "잘못된 초대 링크입니다."),
    _ALREADY_IN_FAMILY(HttpStatus.BAD_REQUEST, "400", "이미 가족에 속해 있습니다."),
    _INVITE_LINK_ALREADY_EXISTS(HttpStatus.FORBIDDEN, "403", "가족 초대 링크가 이미 생성되어 있습니다. 가족 초대 링크 조회를 이용해주세요."),
    _FAMILY_NOT_ACTIVE(HttpStatus.FORBIDDEN, "403", "해당 가족은 구독이 해지되어 있습니다. 따라서 관련 작업이 불가합니다."),
    _ALREADY_IN_ACTIVE_FAMILY(HttpStatus.FORBIDDEN, "403", "이미 활성화된 가족에 속해있습니다. 가족을 옮길 수 없습니다."),
    _NOT_FAMILY_MEMBER(HttpStatus.FORBIDDEN, "403", "해당 가족의 구성원이 아닙니다."),
    _FAMILY_LEADER_NOT_FOUND(HttpStatus.NOT_FOUND, "404", "가족의 리더를 찾을 수 없습니다."),
    _MUST_BE_LEADER_TO_DO(HttpStatus.UNAUTHORIZED, "401", "해당 작업을 수행할 권한이 없습니다."),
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
