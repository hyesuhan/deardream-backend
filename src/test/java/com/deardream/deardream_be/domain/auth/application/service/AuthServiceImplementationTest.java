package com.deardream.deardream_be.domain.auth.application.service;

import com.deardream.deardream_be.domain.auth.application.dto.KakaoDto;
import com.deardream.deardream_be.domain.auth.application.util.KakaoUtil;
import com.deardream.deardream_be.domain.jwt.JwtUtil;
import com.deardream.deardream_be.global.config.RedisConfig;
import com.deardream.deardream_be.member.entity.AuthProvider;
import com.deardream.deardream_be.member.service.MemberService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplementationTest {

    @Mock
    KakaoUtil kakaoUtil;
    @Mock
    JwtUtil jwtUtil;
    @Mock
    RedisConfig redisConfig;
    @Mock
    MemberService memberService;

    @InjectMocks
    AuthServiceImplementation authService;

    @Test
    void loginWithKakao_asks_memberService_not_userRepository_for_registration_status() {
        KakaoDto.OAuthToken token = new KakaoDto.OAuthToken();
        ReflectionTestUtils.setField(token, "access_token", "access-token");

        KakaoDto.KakaoProfile profile = new KakaoDto.KakaoProfile();
        ReflectionTestUtils.setField(profile, "id", 12345L);

        KakaoDto.KakaoProfile.Properties properties = new KakaoDto.KakaoProfile.Properties();
        ReflectionTestUtils.setField(properties, "nickname", "닉네임");
        ReflectionTestUtils.setField(profile, "properties", properties);

        KakaoDto.KakaoProfile.Profile accountProfile = new KakaoDto.KakaoProfile.Profile();
        ReflectionTestUtils.setField(accountProfile, "nickname", "닉네임");

        KakaoDto.KakaoProfile.KakaoAccount account = new KakaoDto.KakaoProfile.KakaoAccount();
        ReflectionTestUtils.setField(account, "profile", accountProfile);
        ReflectionTestUtils.setField(account, "email", "a@b.com");
        ReflectionTestUtils.setField(profile, "kakao_account", account);

        given(kakaoUtil.getAccessToken(any(), any())).willReturn(token);
        given(kakaoUtil.getUserInfo("access-token")).willReturn(profile);
        given(memberService.findAuthSummaryByProviderUserId(AuthProvider.KAKAO, "12345"))
                .willReturn(Optional.empty());
        given(jwtUtil.createTempToken(12345L)).willReturn("temp-token");

        authService.loginWithKakao("code", "redirectUri");

        then(memberService).should().findAuthSummaryByProviderUserId(AuthProvider.KAKAO, "12345");
    }
}
