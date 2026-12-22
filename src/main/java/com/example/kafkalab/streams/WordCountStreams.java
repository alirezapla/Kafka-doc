package com.example.kafkalab.streams;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.KTable;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.Produced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import java.util.Arrays;

@Configuration
@EnableKafkaStreams
public class WordCountStreams {
    @Bean
    public KTable<String, Long> wordCount(StreamsBuilder builder) {
        KTable<String, Long> counts = builder
            .<String, String>stream("wordcount-input")
            .flatMapValues(v -> Arrays.asList(v.toLowerCase().split("\\s+")))
            .groupBy((key, word) -> word)
            .count(Materialized.as("word-count-store"));
        counts.toStream().to("wordcount-output", Produced.with(Serdes.String(), Serdes.Long()));
        return counts;
    }
}
