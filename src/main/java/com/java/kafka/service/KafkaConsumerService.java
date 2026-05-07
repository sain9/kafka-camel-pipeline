package com.java.kafka.service;

import com.java.kafka.dto.OrderRequestEvent;
import com.java.kafka.entity.OrderEntity;
import com.java.kafka.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerService {

    private final OrderRepository orderRepository;

    @KafkaListener(
            topics = "my_topic",
            groupId = "order-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(OrderRequestEvent event) {

        log.info("Consumed Event: {}", event);

        // ✅ Save only SUCCESS payments
        if ("SUCCESS".equalsIgnoreCase(event.getPaymentStatus())) {

            OrderEntity order = OrderEntity.builder()
                    .orderId(event.getOrderId())
                    .username(event.getUsername())
                    .paymentStatus(event.getPaymentStatus())
                    .region(event.getRegion())
                    .timestamp(event.getTimestamp())
                    .build();

            orderRepository.save(order);

            log.info("Order Saved To DB: {}", event.getOrderId());
        }
    }
}