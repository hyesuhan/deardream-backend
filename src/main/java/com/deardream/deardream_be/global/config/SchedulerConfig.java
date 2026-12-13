package com.deardream.deardream_be.global.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

@Configuration
public class SchedulerConfig {

    // @Scheduled가 쓰는 스레드풀을 명시적인 빈으로 등록 — 크기(1)는 기존 Spring 기본값과
    // 동일하게 유지, Micrometer가 executor 지표(active/queued)로 관측할 수 있게 드러내기만 함.
    @Bean
    public TaskScheduler taskScheduler() {
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
        scheduler.setPoolSize(1);
        scheduler.setThreadNamePrefix("scheduled-task-");
        return scheduler;
    }
}
