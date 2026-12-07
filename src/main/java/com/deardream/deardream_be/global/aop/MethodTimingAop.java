package com.deardream.deardream_be.global.aop;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class MethodTimingAop {

    private final MeterRegistry meterRegistry;

    @Around("target(org.springframework.data.jpa.repository.JpaRepository)")
    public Object timeRepository(ProceedingJoinPoint point) throws Throwable {
        return record("jpa.repository.execution", point);
    }

    @Around("execution(public * com.deardream.deardream_be.domain..service..*.*(..))")
    public Object timeService(ProceedingJoinPoint point) throws Throwable {
        return record("domain.service.execution", point);
    }

    private Object record(String metricName, ProceedingJoinPoint point) throws Throwable {
        String methodName = point.getSignature().toShortString();
        Timer.Sample sample = Timer.start(meterRegistry);
        try {
            return point.proceed();
        } finally {
            sample.stop(Timer.builder(metricName)
                    .tag("method", methodName)
                    .register(meterRegistry));
        }
    }
}
