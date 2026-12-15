package com.deardream.deardream_be.member.service;

import com.deardream.deardream_be.member.dto.MemberAuthSummary;
import com.deardream.deardream_be.member.dto.MemberRequestDto;
import com.deardream.deardream_be.member.dto.MemberResponseDto;
import com.deardream.deardream_be.member.dto.RegisterResponseDto;
import com.deardream.deardream_be.member.entity.AuthProvider;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

public interface MemberService {

    RegisterResponseDto register(String tempToken, MemberRequestDto request, MultipartFile profileImage);

    MemberResponseDto getMyInfo(Long memberId);

    MemberResponseDto updateMyInfo(Long memberId, MemberRequestDto request, MultipartFile profileImage);

    void withdraw(Long memberId);

    Optional<MemberAuthSummary> findAuthSummaryByProviderUserId(AuthProvider provider, String providerUserId);
}
