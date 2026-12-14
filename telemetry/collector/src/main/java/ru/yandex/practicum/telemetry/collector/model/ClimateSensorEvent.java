package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@Schema(description = "Событие климатического датчика.")
public class ClimateSensorEvent extends SensorEvent {

    @Schema(description = "Уровень температуры по шкале Цельсия.")
    private int temperatureC;

    @Schema(description = "Влажность.")
    private int humidity;

    @Schema(description = "Уровень CO2.")
    private int co2Level;

    @Override
    public SensorEventType getType() {
        return SensorEventType.CLIMATE_SENSOR_EVENT;
    }
}