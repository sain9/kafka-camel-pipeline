package com.java.kafka.service;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.common.internals.Topic;
import org.apache.kafka.common.protocol.Message;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String Topic = "my_topic";

    public void sendMessage(String message) {
        kafkaTemplate.send(Topic, message);
    }

}
