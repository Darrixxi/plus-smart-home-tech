package ru.yandex.practicum.telemetry.collector.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.avro.specific.SpecificRecordBase;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.telemetry.collector.configuration.KafkaConfig;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

@Slf4j
@Component
public class KafkaEventProducer implements AutoCloseable {

    public static final String SENSORS_EVENTS = "SENSORS_EVENTS";
    public static final String HUBS_EVENTS = "HUBS_EVENTS";

    private final org.apache.kafka.clients.producer.KafkaProducer<String, SpecificRecordBase> producer;
    private final Map<String, String> topics;

    public KafkaEventProducer(KafkaConfig kafkaConfig) {
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaConfig.getBootstrapServers());
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, "io.confluent.kafka.serializers.KafkaAvroSerializer");
        props.put("schema.registry.url", kafkaConfig.getSchemaRegistryUrl());
        props.put(ProducerConfig.ACKS_CONFIG, "all");
        props.put(ProducerConfig.RETRIES_CONFIG, 3);

        this.producer = new org.apache.kafka.clients.producer.KafkaProducer<>(props);

        this.topics = new HashMap<>();
        this.topics.put(SENSORS_EVENTS, "telemetry.sensors.v1");
        this.topics.put(HUBS_EVENTS, "telemetry.hubs.v1");
    }

    public void send(SpecificRecordBase event, String hubId, Instant timestamp, String topicType) {
        String topic = topics.get(topicType);

        ProducerRecord<String, SpecificRecordBase> record = new ProducerRecord<>(
                topic,
                null,
                timestamp.toEpochMilli(),
                hubId,
                event
        );

        log.trace("Сохраняю событие {} связанное с хабом {} в топик {}",
                event.getClass().getSimpleName(), hubId, topic);

        producer.send(record);
    }

    @Override
    public void close() {
        if (producer != null) {
            producer.close();
        }
    }
}