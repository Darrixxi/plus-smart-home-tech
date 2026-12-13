package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "Представляет действие, которое должно быть выполнено устройством.")
public class DeviceAction {

    @Schema(description = "Идентификатор датчика, связанного с действием.")
    private String sensorId;

    @Schema(description = "Тип действия.")
    private ActionType type;

    @Schema(description = "Необязательное значение, связанное с действием.")
    private Integer value;
}