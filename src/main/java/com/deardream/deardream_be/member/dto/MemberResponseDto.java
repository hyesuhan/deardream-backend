package com.deardream.deardream_be.member.dto;

import com.deardream.deardream_be.member.entity.Member;
import com.deardream.deardream_be.member.entity.Role;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
public class MemberResponseDto {

    private Long id;
    private String name;
    private LocalDate birth;
    private Role role;
    private LocalDateTime createdAt;

    public static MemberResponseDto of(Member member) {
        return MemberResponseDto.builder()
                .id(member.getId())
                .name(member.getName())
                .birth(member.getBirth())
                .role(member.getRole())
                .createdAt(member.getCreatedAt())
                .build();
    }
}
