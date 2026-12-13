package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Операции, которые могут быть использованы в условиях.")
public enum ConditionOperation {
    EQUALS, GREATER_THAN, LOWER_THAN
}