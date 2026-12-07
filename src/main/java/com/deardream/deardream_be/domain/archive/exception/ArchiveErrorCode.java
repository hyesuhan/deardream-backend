package com.deardream.deardream_be.domain.archive.exception;

import com.deardream.deardream_be.global.apiPayload.code.BaseErrorCode;
import com.deardream.deardream_be.global.apiPayload.code.errorDto.ReasonDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ArchiveErrorCode implements BaseErrorCode {
    _PDF_GENERATION_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "500", "PDF 생성에 실패하였습니다."),
    _PDF_UPLOAD_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "500", "PDF 업로드에 실패하였습니다."),
    _PDF_DOWNLOAD_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "500", "PDF 다운로드에 실패하였습니다."),
    _PDF_DELETE_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "500", "PDF 삭제에 실패하였습니다."),
    _ARCHIVE_DELIVERY_STATUS_ALREADY_SAME(HttpStatus.BAD_REQUEST, "400", "이미 해당 월의 아카이브 배달 상태와 동일합니다."),
    _ARCHIVE_ALREADY_EXISTS(HttpStatus.FORBIDDEN, "403", "이미 해당 월의 아카이브가 존재합니다."),
    _ARCHIVE_NOT_FOUND(HttpStatus.NOT_FOUND, "404", "해당 아카이브를 찾을 수 없습니다."),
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
