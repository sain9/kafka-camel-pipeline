package com.java.kafka.controller;

import com.java.kafka.dto.MessageRequest;
import com.java.kafka.dto.OrderRequest;
import com.java.kafka.dto.OrderRequestEvent;
import com.java.kafka.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/kafka")
public class KafkaController {
    private final KafkaProducerService kafkaProducerService;

    @PostMapping("/send")
    public String sendMessage(@RequestBody OrderRequest request){
        kafkaProducerService.sendMessage(request);
        return "Message Sent!";
    }

}
