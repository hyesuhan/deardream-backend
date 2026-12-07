package com.deardream.deardream_be.domain.post.exception;

import com.deardream.deardream_be.global.apiPayload.code.BaseErrorCode;
import com.deardream.deardream_be.global.apiPayload.code.errorDto.ReasonDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum PostErrorCode implements BaseErrorCode {
    _POST_NOT_FOUND(HttpStatus.NOT_FOUND, "404", "해당 게시글을 찾을 수 없습니다."),
    _NOT_AUTHOR_OF_POST(HttpStatus.FORBIDDEN, "403", "해당 게시글의 작성자가 아닙니다."),
    _AUTHORITY_NOT_MATCH(HttpStatus.BAD_REQUEST, "400", "해당 게시글의 작성자와 일치하지 않습니다."),
    _IMAGE_ONLY_TWO(HttpStatus.BAD_REQUEST, "400", "이미지는 최대 2장까지 업로드 가능합니다."),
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
