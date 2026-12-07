package com.deardream.deardream_be.global.apiPayload.code.status;

import com.deardream.deardream_be.global.apiPayload.code.BaseErrorCode;
import com.deardream.deardream_be.global.apiPayload.code.errorDto.ReasonDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorStatus implements BaseErrorCode {
    // 500 Internal Server Error
    _INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "500", "서버 에러, 관리자에게 문의 바랍니다."),
    _DATABASE_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "500", "데이터베이스 에러, 관리자에게 문의 바랍니다."),
    _FILE_UPLOAD_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "500", "파일 업로드에 실패하였습니다."),
    _FILE_DOWNLOAD_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "500", "파일 다운로드에 실패하였습니다."),
    _FILE_DELETE_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "500", "파일 삭제에 실패하였습니다."),
    _FILE_DOWNLOAD_ERROR_FROM_URL(HttpStatus.INTERNAL_SERVER_ERROR, "500", "URL로부터 파일을 다운받는 것에 실패했습니다."),

    // 400 Bad Request
    _BAD_REQUEST(HttpStatus.BAD_REQUEST, "400", "잘못된 요청입니다."),
    _S3_DELETE_ERROR(HttpStatus.BAD_REQUEST, "400", "S3에서 파일 삭제에 실패하였습니다."),
    _IMAGE_MAX_SIZE(HttpStatus.BAD_REQUEST, "400", "이미지 최대 크기는 5MB입니다."),
    _IMAGE_UPLOAD_FAIL(HttpStatus.BAD_REQUEST, "400", "이미지 업로드에 실패하였습니다."),
    _IMAGE_DELETE_FAIL(HttpStatus.BAD_REQUEST, "400", "이미지 삭제에 실패하였습니다."),
    _IMAGE_NOT_SUPPORTED(HttpStatus.BAD_REQUEST, "400", "지원하지 않는 이미지 형식입니다. (jpg, jpeg, png, gif)"),

    // 404 Not Found
    _IMAGE_NOT_FOUND(HttpStatus.NOT_FOUND, "404", "이미지를 찾을 수 없습니다."),

    // (Optional) 추가 가능
    _METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "405", "허용되지 않은 메서드입니다."),
    _UNSUPPORTED_MEDIA_TYPE(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "415", "지원하지 않는 미디어 타입입니다."),
    _TOO_MANY_REQUESTS(HttpStatus.TOO_MANY_REQUESTS, "429", "요청이 너무 많습니다. 잠시 후 다시 시도하세요."),
    _SERVICE_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE, "503", "서비스를 사용할 수 없습니다. 점검 중일 수 있습니다."),
    _BAD_GATEWAY(HttpStatus.BAD_GATEWAY, "502", "외부 서비스로부터 올바르지 않은 응답을 받았습니다."),
    _GATEWAY_TIMEOUT(HttpStatus.GATEWAY_TIMEOUT, "504", "외부 서비스 응답이 지연되고 있습니다. 잠시 후 다시 시도해주세요."),
    _IMAGE_SIZE_EXCEEDED(HttpStatus.PAYLOAD_TOO_LARGE, "413", "이미지 크기가 너무 큽니다. 최대 1MB까지 가능합니다."),
    _FILE_EXTENSION_ERROR(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "415", "지원하지 않는 파일 확장자입니다. (pdf, jpg, jpeg, png)"),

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
                .build()
                ;
    }
}
