package com.java.kafka.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequest {
    private String username;
    private String paymentStatus;
    private String region;
}
