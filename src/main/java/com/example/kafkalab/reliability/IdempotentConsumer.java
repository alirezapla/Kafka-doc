package com.example.kafkalab.reliability;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class IdempotentConsumer {
    private final Set<String> processedKeys = ConcurrentHashMap.newKeySet();
    @KafkaListener(topics = "idempotent-topic", groupId = "idempotent-group", containerFactory = "manualAckFactory")
    public void consume(ConsumerRecord<String, String> record, Acknowledgment ack) {
        String businessId = record.key();
        if (processedKeys.contains(businessId)) {
            log.info("[idempotent] duplicate, skipping key={}", businessId);
            ack.acknowledge();
            return;
        }
        log.info("[idempotent] processing key={}, value={}", businessId, record.value());
        processedKeys.add(businessId);
        ack.acknowledge();
    }
}
