package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@Schema(description = "Событие датчика движения.")
public class MotionSensorEvent extends SensorEvent {

    @Schema(description = "Качество связи.")
    private int linkQuality;

    @Schema(description = "Наличие движения.")
    private boolean motion;

    @Schema(description = "Напряжение.")
    private int voltage;

    @Override
    public SensorEventType getType() {
        return SensorEventType.MOTION_SENSOR_EVENT;
    }
}