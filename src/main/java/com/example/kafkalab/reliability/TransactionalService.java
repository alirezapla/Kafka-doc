package com.example.kafkalab.reliability;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionalService {
    private final KafkaTemplate<String, String> kafkaTemplate;
    @Transactional("kafkaTransactionManager")
    @KafkaListener(topics = "tx-input", groupId = "tx-group", containerFactory = "manualAckFactory")
    public void consumeAndProduce(ConsumerRecord<String, String> record, Acknowledgment ack) {
        log.info("[tx] input key={}, value={}", record.key(), record.value());
        kafkaTemplate.send("tx-output", record.key(), "processed: " + record.value());
        ack.acknowledge();
    }
}
