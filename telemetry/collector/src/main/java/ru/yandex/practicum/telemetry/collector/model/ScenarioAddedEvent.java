package ru.yandex.practicum.telemetry.collector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@Schema(description = "Событие добавления сценария в систему. Содержит информацию о названии сценария, условиях и действиях.")
public class ScenarioAddedEvent extends HubEvent {

    @Schema(description = "Название добавленного сценария. Должно содержать не менее 3 символов.")
    @NotBlank
    private String name;

    @Schema(description = "Список условий, которые связаны со сценарием. Не может быть пустым.")
    @NotNull
    private java.util.List<ScenarioCondition> conditions;

    @Schema(description = "Список действий, которые должны быть выполнены в рамках сценария. Не может быть пустым.")
    @NotNull
    private java.util.List<DeviceAction> actions;

    @Override
    public HubEventType getType() {
        return HubEventType.SCENARIO_ADDED;
    }
}