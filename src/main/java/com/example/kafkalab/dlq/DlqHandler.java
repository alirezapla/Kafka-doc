package com.example.kafkalab.dlq;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DlqHandler {
    private final KafkaTemplate<String, String> kafkaTemplate;
    @KafkaListener(topics = "manual-topic", groupId = "dlq-demo-group", containerFactory = "manualAckFactory")
    public void consume(ConsumerRecord<String, String> record, Acknowledgment ack) {
        try {
            if (record.value().contains("POISON")) throw new RuntimeException("Poison message");
            log.info("[dlq-demo] processed: {}", record.value());
        } catch (Exception e) {
            log.error("[dlq-demo] sending to DLQ: {}", record.value());
            kafkaTemplate.send("dlq-topic", record.key(), "DLQ: " + record.value());
        } finally {
            ack.acknowledge();
        }
    }
    @KafkaListener(topics = "dlq-topic", groupId = "dlq-monitor")
    public void monitorDlq(ConsumerRecord<String, String> record) {
        log.warn("[DLQ] key={}, value={}", record.key(), record.value());
    }
}
