package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "Условие сценария, которое содержит информацию о датчике, типе условия, операции и значении.")
public class ScenarioCondition {

    @Schema(description = "Идентификатор датчика, связанного с условием.")
    private String sensorId;

    @Schema(description = "Тип условия.")
    private ConditionType type;

    @Schema(description = "Операция условия.")
    private ConditionOperation operation;

    @Schema(description = "Значение, используемое в условии.")
    private Integer value;
}