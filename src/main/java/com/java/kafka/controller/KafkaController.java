package com.java.kafka.controller;

import com.java.kafka.dto.MessageRequest;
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
    public String sendMessage(@RequestBody MessageRequest request){
        kafkaProducerService.sendMessage(request.getMessage());
        return "Message Sent! " + request.getMessage();
    }

}
