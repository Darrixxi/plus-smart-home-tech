package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@Schema(description = "Событие климатического датчика, содержащее информацию о температуре, влажности и уровне CO2.")
public class ClimateSensorEvent extends SensorEvent {

    @Schema(description = "Уровень температуры по шкале Цельсия.")
    @NotNull
    private Integer temperatureC;

    @Schema(description = "Влажность.")
    @NotNull
    private Integer humidity;

    @Schema(description = "Уровень CO2.")
    @NotNull
    private Integer co2Level;

    @Override
    public SensorEventType getType() {
        return SensorEventType.CLIMATE_SENSOR_EVENT;
    }
}