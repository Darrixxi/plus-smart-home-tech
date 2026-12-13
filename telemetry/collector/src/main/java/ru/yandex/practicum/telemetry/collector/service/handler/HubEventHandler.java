package ru.yandex.practicum.telemetry.collector.service.handler;

import ru.yandex.practicum.telemetry.collector.model.HubEvent;
import ru.yandex.practicum.telemetry.collector.model.HubEventType;

public interface HubEventHandler {
    void handle(HubEvent event);

    HubEventType getMessageType();
}