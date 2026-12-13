package com.deardream.deardream_be.domain.post.service;

import com.deardream.deardream_be.domain.family.repository.FamilyRepository;
import com.deardream.deardream_be.domain.post.Post;
import com.deardream.deardream_be.domain.post.dto.PostResponseDto;
import com.deardream.deardream_be.domain.post.repository.PostImageRepository;
import com.deardream.deardream_be.domain.post.repository.PostRepository;
import com.deardream.deardream_be.domain.user.entity.User;
import com.deardream.deardream_be.domain.user.repository.UserRepository;
import com.deardream.deardream_be.global.config.S3Config;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock PostImageRepository postImageRepository;
    @Mock PostRepository postRepository;
    @Mock PostImageService postImageService;
    @Mock S3Config s3Config;
    @Mock UserRepository userRepository;
    @Mock FamilyRepository familyRepository;

    @InjectMocks
    PostService postService;

    @Test
    void getPostsByYearMonth_does_not_throw_when_authors_relation_is_null() {
        User authorWithNoRelation = User.builder().kakaoId(1L).name("리더").build();
        ReflectionTestUtils.setField(authorWithNoRelation, "id", 1L);

        Post post = Post.builder().author(authorWithNoRelation).content("내용").build();
        ReflectionTestUtils.setField(post, "id", 10L);

        given(postRepository.findByFamilyIdAndYearAndMonth(5L, 2026, 6)).willReturn(List.of(post));
        given(postImageRepository.findByPost(post)).willReturn(List.of());

        List<PostResponseDto> result = postService.getPostsByYearMonth(5L, 2026, 6);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getRelations()).isNull();
    }
}
