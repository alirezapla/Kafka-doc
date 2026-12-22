package com.example.kafkalab.controller;
import com.example.kafkalab.producer.MessageProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LabController {
    private final MessageProducer producer;
    @PostMapping("/send/{topic}")
    public String send(@PathVariable String topic, @RequestParam String key, @RequestBody String value) {
        producer.send(topic, key, value);
        return "sent to " + topic;
    }
}
