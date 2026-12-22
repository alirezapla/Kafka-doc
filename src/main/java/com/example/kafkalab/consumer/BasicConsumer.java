package com.example.kafkalab.consumer;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class BasicConsumer {
    @KafkaListener(topics = "basic-topic", groupId = "basic-group")
    public void consume(ConsumerRecord<String, String> record) {
        log.info("[basic] key={}, partition={}, offset={}, value={}",
                record.key(), record.partition(), record.offset(), record.value());
    }
}
