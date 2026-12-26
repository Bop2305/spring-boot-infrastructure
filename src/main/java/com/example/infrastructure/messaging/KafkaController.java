package com.example.infrastructure.messaging;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/messages")
public class KafkaController {

    private final KafkaMessageProducer producer;

    public KafkaController(KafkaMessageProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Map<String, String> publish(@Valid @RequestBody MessageRequest request) {
        producer.send(request.message());
        return Map.of("status", "accepted", "topic", KafkaMessageProducer.TOPIC);
    }
}
