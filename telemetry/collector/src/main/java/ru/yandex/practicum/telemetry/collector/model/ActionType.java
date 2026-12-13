package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Перечисление возможных типов действий при срабатывании условия активации сценария.")
public enum ActionType {
    ACTIVATE, DEACTIVATE, INVERSE, SET_VALUE
}