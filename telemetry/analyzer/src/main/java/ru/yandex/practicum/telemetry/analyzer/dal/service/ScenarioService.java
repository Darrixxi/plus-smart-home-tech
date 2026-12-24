package ru.yandex.practicum.telemetry.analyzer.dal.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.yandex.practicum.kafka.telemetry.event.ActionTypeAvro;
import ru.yandex.practicum.kafka.telemetry.event.DeviceActionAvro;
import ru.yandex.practicum.kafka.telemetry.event.ScenarioAddedEventAvro;
import ru.yandex.practicum.kafka.telemetry.event.ScenarioConditionAvro;
import ru.yandex.practicum.telemetry.analyzer.dal.entity.Action;
import ru.yandex.practicum.telemetry.analyzer.dal.entity.Condition;
import ru.yandex.practicum.telemetry.analyzer.dal.entity.ConditionOperation;
import ru.yandex.practicum.telemetry.analyzer.dal.entity.Scenario;
import ru.yandex.practicum.telemetry.analyzer.dal.repository.ScenarioRepository;
import ru.yandex.practicum.telemetry.analyzer.dal.repository.SensorRepository;
import ru.yandex.practicum.telemetry.analyzer.exceptions.RpcPreconditionFailedException; // <-- Новое имя

import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@Service
@Transactional
@RequiredArgsConstructor
public class ScenarioService {
    private final ScenarioRepository scenarioRepository;
    private final SensorRepository sensorRepository;

    public Scenario save(ScenarioAddedEventAvro event, String hubId) {
        Set<String> sensors = new HashSet<>();
        event.getConditions().forEach(condition -> sensors.add(condition.getSensorId()));
        event.getActions().forEach(action -> sensors.add(action.getSensorId()));

        if (!sensorRepository.existsByIdInAndHubId(sensors, hubId)) {
            throw new RpcPreconditionFailedException("Невозможно создать сценарий с неизвестным устройством");
        }

        Scenario scenario = scenarioRepository.findByHubIdAndName(hubId, event.getName())
                .orElseGet(() -> {
                    Scenario newScenario = new Scenario();
                    newScenario.setName(event.getName());
                    newScenario.setHubId(hubId);
                    return newScenario;
                });

        scenario.getConditions().clear();
        scenario.getActions().clear();

        for (ScenarioConditionAvro eventCondition : event.getConditions()) {
            Condition condition = new Condition();
            condition.setType(eventCondition.getType());
            condition.setOperation(ConditionOperation.from(eventCondition.getOperation()));
            condition.setValue(mapValue(eventCondition.getValue()));
            scenario.addCondition(eventCondition.getSensorId(), condition);
        }

        for (DeviceActionAvro eventAction : event.getActions()) {
            Action action = new Action();
            action.setType(eventAction.getType());
            if (eventAction.getType().equals(ActionTypeAvro.SET_VALUE)) {
                action.setValue(mapValue(eventAction.getValue()));
            }
            scenario.addAction(eventAction.getSensorId(), action);
        }

        return scenarioRepository.save(scenario);
    }

    public void delete(String name, String hubId) {
        scenarioRepository.findByHubIdAndName(hubId, name).ifPresent(scenarioRepository::delete);
    }

    private Integer mapValue(Object value) {
        if (value instanceof Integer i) return i;
        if (value instanceof Boolean b) return b ? 1 : 0;
        return null;
    }
}