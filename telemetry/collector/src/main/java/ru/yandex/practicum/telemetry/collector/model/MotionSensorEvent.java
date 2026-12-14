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
@Schema(description = "Событие датчика движения.")
public class MotionSensorEvent extends SensorEvent {

    @Schema(description = "Качество связи.")
    @NotNull
    @JsonProperty("link_quality")
    private Integer linkQuality;

    @Schema(description = "Наличие движения.")
    @NotNull
    @JsonProperty("motion")
    private Boolean motion;

    @Schema(description = "Напряжение.")
    @NotNull
    @JsonProperty("voltage")
    private Integer voltage;

    @Override
    public SensorEventType getType() {
        return SensorEventType.MOTION_SENSOR_EVENT;
    }
}