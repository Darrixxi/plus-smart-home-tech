package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@Schema(description = "Событие датчика освещенности, содержащее информацию о качестве связи и уровне освещенности.")
public class LightSensorEvent extends SensorEvent {

    @Schema(description = "Качество связи.")
    private Integer linkQuality;

    @Schema(description = "Уровень освещенности.")
    private Integer luminosity;

    @Override
    public SensorEventType getType() {
        return SensorEventType.LIGHT_SENSOR_EVENT;
    }
}