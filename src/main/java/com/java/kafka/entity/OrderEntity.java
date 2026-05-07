package com.java.kafka.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderEntity {

    @Id
    private String orderId;

    private String username;

    private String paymentStatus;

    private String region;

    private Instant timestamp;
}