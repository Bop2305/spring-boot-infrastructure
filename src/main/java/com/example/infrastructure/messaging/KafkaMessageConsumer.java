package com.example.infrastructure.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaMessageConsumer {

    private static final Logger log = LoggerFactory.getLogger(KafkaMessageConsumer.class);

    @KafkaListener(topics = KafkaMessageProducer.TOPIC, groupId = "infrastructure-demo")
    public void consume(String message) {
        log.info("Received Kafka message: {}", message);
    }
}
