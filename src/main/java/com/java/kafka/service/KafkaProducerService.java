package com.java.kafka.service;

import com.java.kafka.dto.OrderRequest;
import com.java.kafka.dto.OrderRequestEvent;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.common.protocol.Message;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

import static org.springframework.kafka.support.KafkaHeaders.TOPIC;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {
    private final KafkaTemplate<String, OrderRequestEvent> kafkaTemplate;
    private final String Topic = "my_topic";

    public void sendMessage(OrderRequest request) {

        // 🔥 Mapping moved here
        OrderRequestEvent event = new OrderRequestEvent(
                request.getUsername(),
                request.getOrderId(),
                request.getPaymentStatus(),
                request.getRegion(),
                Instant.now()
        );

        kafkaTemplate.send(Topic, event);
    }


}
