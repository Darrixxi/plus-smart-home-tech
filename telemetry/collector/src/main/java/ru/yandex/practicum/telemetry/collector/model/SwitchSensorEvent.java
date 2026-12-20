package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@Schema(description = "Событие датчика переключателя.")
public class SwitchSensorEvent extends SensorEvent {

    @Schema(description = "Текущее состояние переключателя.")
    @NotNull
    private boolean state;

    @Override
    @Schema(description = "Тип события датчика переключателя.")
    public SensorEventType getType() {
        return SensorEventType.SWITCH_SENSOR_EVENT;
    }
}