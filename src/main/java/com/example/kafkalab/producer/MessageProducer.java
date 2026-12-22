package com.example.kafkalab.producer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    public void send(String topic, String key, String value) {
        kafkaTemplate.send(topic, key, value).whenComplete((result, ex) -> {
            if (ex == null) {
                var md = result.getRecordMetadata();
                log.info("Sent -> topic={}, partition={}, offset={}", md.topic(), md.partition(), md.offset());
            } else {
                log.error("Send failed: {}", ex.getMessage());
            }
        });
    }
}
