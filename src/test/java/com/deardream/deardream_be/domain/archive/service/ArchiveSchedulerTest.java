package com.deardream.deardream_be.domain.archive.service;

import com.deardream.deardream_be.domain.archive.dto.ArchiveInfoDto;
import com.deardream.deardream_be.domain.family.repository.FamilyRepository;
import com.deardream.deardream_be.domain.post.dto.PostResponseDto;
import com.deardream.deardream_be.domain.post.service.PostService;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.BDDMockito.willThrow;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class ArchiveSchedulerTest {

    @Mock FamilyRepository familyRepository;
    @Mock PostService postService;
    @Mock PdfRender pdfRender;
    @Mock ArchiveService archiveService;

    ArchiveScheduler scheduler;

    @BeforeEach
    void setUp() {
        scheduler = new ArchiveScheduler(familyRepository, postService, pdfRender, archiveService, new SimpleMeterRegistry());
    }

    @Test
    void testArchive_processes_every_family_not_just_the_first() throws Exception {
        given(familyRepository.findAllFamilyIds()).willReturn(List.of(1L, 2L, 3L));
        given(postService.getPostsByYearMonth(anyLong(), anyInt(), anyInt())).willReturn(List.of());
        given(archiveService.getArchiveFamilyInfo(anyInt(), anyInt(), anyLong())).willReturn(ArchiveInfoDto.builder().build());

        scheduler.testArchive();

        then(pdfRender).should(times(3))
                .generatePdfFromHtml(anyString(), anyList(), isA(ArchiveInfoDto.class), anyLong());
    }

    @Test
    void testArchive_still_processes_remaining_families_when_one_throws() throws Exception {
        given(familyRepository.findAllFamilyIds()).willReturn(List.of(1L, 2L, 3L));
        given(postService.getPostsByYearMonth(anyLong(), anyInt(), anyInt())).willReturn(List.of());
        given(archiveService.getArchiveFamilyInfo(anyInt(), anyInt(), anyLong())).willReturn(ArchiveInfoDto.builder().build());

        willThrow(new RuntimeException("family 2 boom"))
                .given(pdfRender)
                .generatePdfFromHtml(anyString(), anyList(), isA(ArchiveInfoDto.class), eq(2L));

        scheduler.testArchive();

        then(pdfRender).should().generatePdfFromHtml(anyString(), anyList(), isA(ArchiveInfoDto.class), eq(1L));
        then(pdfRender).should().generatePdfFromHtml(anyString(), anyList(), isA(ArchiveInfoDto.class), eq(3L));
    }
}
