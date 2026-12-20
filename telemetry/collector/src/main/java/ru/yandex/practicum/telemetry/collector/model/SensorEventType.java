package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Перечисление типов событий датчиков. Определяет различные типы событий, которые могут быть связаны с датчиками.")
public enum SensorEventType {

    @Schema(description = "Событие датчика движения.")
    MOTION_SENSOR_EVENT,

    @Schema(description = "Событие датчика температуры.")
    TEMPERATURE_SENSOR_EVENT,

    @Schema(description = "Событие датчика освещенности.")
    LIGHT_SENSOR_EVENT,

    @Schema(description = "Событие климатического датчика.")
    CLIMATE_SENSOR_EVENT,

    @Schema(description = "Событие датчика переключателя.")
    SWITCH_SENSOR_EVENT
}