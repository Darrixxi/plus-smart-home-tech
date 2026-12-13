package ru.yandex.practicum.telemetry.collector;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ru.yandex.practicum.telemetry.Loggable;

@Slf4j
@SpringBootApplication
@Loggable
public class Collector {
    public static void main(String[] args) {
        SpringApplication.run(Collector.class, args);
    }
}