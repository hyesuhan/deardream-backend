package com.deardream.deardream_be.member.entity;

import com.deardream.deardream_be.global.common.BaseEntity;
import com.deardream.deardream_be.member.dto.MemberRequestDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDate;

@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "member")
@SQLDelete(sql = "UPDATE member SET deleted_at = NOW() WHERE id = ?")
@SQLRestriction("deleted_at IS NULL")
public class Member extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String profileImage;

    private String profileImageKey;

    private LocalDate birth;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    public void completeRegistration(MemberRequestDto dto, String profileImage, String profileImageKey) {
        this.name = dto.getName();
        this.birth = dto.getBirth();
        this.profileImage = profileImage;
        this.profileImageKey = profileImageKey;
        this.role = Role.USER;
    }

    public void updateMemberInfo(MemberRequestDto dto, String profileImage, String profileImageKey) {
        if (dto.getName() != null) this.name = dto.getName();
        if (dto.getBirth() != null) this.birth = dto.getBirth();
        if (profileImage != null) this.profileImage = profileImage;
        if (profileImageKey != null) this.profileImageKey = profileImageKey;
    }
}
