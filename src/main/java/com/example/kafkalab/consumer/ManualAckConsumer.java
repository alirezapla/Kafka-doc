package com.example.kafkalab.consumer;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ManualAckConsumer {
    @KafkaListener(topics = "manual-topic", groupId = "manual-group", containerFactory = "manualAckFactory")
    public void consume(ConsumerRecord<String, String> record, Acknowledgment ack) {
        try {
            log.info("[manual] processing key={}, offset={}", record.key(), record.offset());
            ack.acknowledge();
        } catch (Exception e) {
            log.error("Processing failed, not committing offset", e);
        }
    }
}
