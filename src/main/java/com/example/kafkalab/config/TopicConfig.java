package com.example.kafkalab.config;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class TopicConfig {
    @Bean public NewTopic basicTopic() { return TopicBuilder.name("basic-topic").partitions(3).replicas(1).build(); }
    @Bean public NewTopic manualTopic() { return TopicBuilder.name("manual-topic").partitions(3).replicas(1).build(); }
    @Bean public NewTopic idempotentTopic() { return TopicBuilder.name("idempotent-topic").partitions(3).replicas(1).build(); }
    @Bean public NewTopic txInputTopic() { return TopicBuilder.name("tx-input").partitions(1).replicas(1).build(); }
    @Bean public NewTopic txOutputTopic() { return TopicBuilder.name("tx-output").partitions(1).replicas(1).build(); }
    @Bean public NewTopic dlqTopic() { return TopicBuilder.name("dlq-topic").partitions(1).replicas(1).build(); }
    @Bean public NewTopic wordCountInput() { return TopicBuilder.name("wordcount-input").partitions(2).replicas(1).build(); }
    @Bean public NewTopic wordCountOutput() { return TopicBuilder.name("wordcount-output").partitions(2).replicas(1).build(); }
}
