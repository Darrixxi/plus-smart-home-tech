package ru.yandex.practicum.telemetry;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("@within(loggable)")
    public void logBefore(JoinPoint joinPoint, Loggable loggable) {
        log.info("Метод {} вызван", joinPoint.getSignature().getName());
    }
}