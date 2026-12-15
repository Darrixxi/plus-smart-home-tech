package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@Schema(description = "Событие датчика температуры.")
public class TemperatureSensorEvent extends SensorEvent {

    @Schema(description = "Уровень температуры по шкале Цельсия.")
    @NotNull
    private int temperatureC;

    @Schema(description = "Уровень температуры по шкале Фаренгейта.")
    @NotNull
    private int temperatureF;

    @Override
    @Schema(description = "Тип события датчика температуры.")
    public SensorEventType getType() {
        return SensorEventType.TEMPERATURE_SENSOR_EVENT;
    }
}