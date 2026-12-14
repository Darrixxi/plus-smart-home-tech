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
@Schema(description = "Событие датчика освещенности.")
public class LightSensorEvent extends SensorEvent {

    @Schema(description = "Качество связи.")
    @NotNull
    @JsonProperty("link_quality")
    private Integer linkQuality;

    @Schema(description = "Уровень освещенности.")
    @NotNull
    @JsonProperty("luminosity")
    private Integer luminosity;

    @Override
    public SensorEventType getType() {
        return SensorEventType.LIGHT_SENSOR_EVENT;
    }
}