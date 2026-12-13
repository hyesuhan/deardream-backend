package com.deardream.deardream_be.domain.archive.service;

import com.deardream.deardream_be.domain.archive.dto.ArchiveInfoDto;
import com.deardream.deardream_be.domain.archive.service.PdfRender;
import com.deardream.deardream_be.domain.family.repository.FamilyRepository;
import com.deardream.deardream_be.domain.post.dto.PostResponseDto;
import com.deardream.deardream_be.domain.post.service.PostService;
import com.deardream.deardream_be.global.apiPayload.ApiResponse;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Component
@RequiredArgsConstructor
@Slf4j
public class ArchiveScheduler {

    private final FamilyRepository familyRepository;
    private final PostService postService;
    private final PdfRender pdfRender;
    private final ArchiveService archiveService;
    private final MeterRegistry meterRegistry;

    // 배치가 지금 돌고 있는지(0/1) — 스케줄러 스레드 공유 문제를 다른 패널(스케줄러 큐 길이 등)과
    // 같은 타임라인에 겹쳐 보기 위한 게이지. 순차 처리라 1을 넘어갈 일은 없음.
    private final AtomicInteger inProgress = new AtomicInteger(0);

    @Scheduled(cron = "0 0 0 1 * ?") // 매월 1일 자정에 실행
    public void testArchive() throws Exception {
        meterRegistry.gauge("archive.batch.in_progress", inProgress);
        inProgress.set(1);
        Timer.Sample batchSample = Timer.start(meterRegistry);

        try {
            List<Long> familyIds = familyRepository.findAllFamilyIds();

            // ex) 2025-07-02
            LocalDate now = LocalDate.now(ZoneId.of("Asia/Seoul"));
            LocalDate target = now.minusMonths(1); // → 2025-06-01

            int targetYear = target.getYear();
            int targetMonth = target.getMonthValue();

            // 모든 familyId에 대해서 실행 — 한 family가 실패해도 나머지는 계속 처리한다.
            for (Long familyId : familyIds) {
                try {
                    String fileName = "Archive" + familyId + now + ".pdf";
                    List<PostResponseDto> postRequests = postService.getPostsByYearMonth(familyId, targetYear, targetMonth);

                    ArchiveInfoDto archiveInfoDto = archiveService.getArchiveFamilyInfo(targetYear, targetMonth, familyId);

                    pdfRender.generatePdfFromHtml(
                            fileName,
                            postRequests,
                            archiveInfoDto,
                            familyId
                    );
                    Counter.builder("archive.batch.family")
                            .tag("result", "success")
                            .register(meterRegistry)
                            .increment();
                } catch (Exception e) {
                    log.error("월간 아카이브 생성 실패: familyId={}", familyId, e);
                    Counter.builder("archive.batch.family")
                            .tag("result", "failure")
                            .register(meterRegistry)
                            .increment();
                    // 재시도 로직은 아직 없음 — "실패"만 집계되고 "재시도"는 0으로 고정됨.
                    // Spring Batch 도입 전까지는 수치가 아니라 사실 그대로.
                }
            }
        } finally {
            batchSample.stop(Timer.builder("archive.batch.duration").register(meterRegistry));
            inProgress.set(0);
        }
    }
}
