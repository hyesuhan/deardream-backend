package com.deardream.deardream_be.member.dto;

import com.deardream.deardream_be.member.entity.Role;

public record MemberAuthSummary(Long memberId, Role role) {
}
