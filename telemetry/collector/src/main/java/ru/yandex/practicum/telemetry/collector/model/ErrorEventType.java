package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Перечисление типов ошибок.")
public enum ErrorEventType {
    BAD_REQUEST,
    INTERNAL_SERVER_ERROR
}