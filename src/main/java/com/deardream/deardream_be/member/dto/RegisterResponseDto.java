package com.deardream.deardream_be.member.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RegisterResponseDto {
    private MemberResponseDto member;
    private String accessToken;
    private String refreshToken;
}
