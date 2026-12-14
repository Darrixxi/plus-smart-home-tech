package ru.yandex.practicum.telemetry.collector.model;

import com.fasterxml.jackson.annotation.JsonProperty;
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
    @JsonProperty("temperature_c")
    private Integer temperatureC;

    @Schema(description = "Уровень температуры по шкале Фаренгейта.")
    @NotNull
    @JsonProperty("temperature_f")
    private Integer temperatureF;

    @Override
    public SensorEventType getType() {
        return SensorEventType.TEMPERATURE_SENSOR_EVENT;
    }
}