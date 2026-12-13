package ru.yandex.practicum.telemetry.collector.service.handler.hub;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.kafka.telemetry.event.*;
import ru.yandex.practicum.telemetry.collector.model.HubEvent;
import ru.yandex.practicum.telemetry.collector.model.HubEventType;
import ru.yandex.practicum.telemetry.collector.model.ScenarioAddedEvent;
import ru.yandex.practicum.telemetry.collector.service.KafkaEventProducer;
import ru.yandex.practicum.telemetry.collector.utils.EnumMapper;

import java.util.List;
import java.util.stream.Collectors;

@Component(value = "SCENARIO_ADDED")
public class ScenarioAddedHubEventHandler extends BaseHubEventHandler<ScenarioAddedEventAvro> {

    public ScenarioAddedHubEventHandler(KafkaEventProducer producer) {
        super(producer);
    }

    @Override
    public HubEventType getMessageType() {
        return HubEventType.SCENARIO_ADDED;
    }

    @Override
    protected ScenarioAddedEventAvro mapToAvro(HubEvent event) {
        ScenarioAddedEvent _event = (ScenarioAddedEvent) event;

        List<ScenarioConditionAvro> conditions = _event.getConditions().stream()
                .map(c -> ScenarioConditionAvro.newBuilder()
                        .setSensorId(c.getSensorId())
                        .setType(EnumMapper.map(c.getType(), ConditionTypeAvro.class))
                        .setOperation(EnumMapper.map(c.getOperation(), ConditionOperationAvro.class))
                        .setValue(c.getValue())
                        .build())
                .collect(Collectors.toList());

        List<DeviceActionAvro> actions = _event.getActions().stream()
                .map(a -> DeviceActionAvro.newBuilder()
                        .setSensorId(a.getSensorId())
                        .setType(EnumMapper.map(a.getType(), ActionTypeAvro.class))
                        .setValue(a.getValue())
                        .build())
                .collect(Collectors.toList());

        return ScenarioAddedEventAvro.newBuilder()
                .setName(_event.getName())
                .setConditions(conditions)
                .setActions(actions)
                .build();
    }
}