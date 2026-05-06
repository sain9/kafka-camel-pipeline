//package com.java.kafka.service;
//
//import com.java.kafka.dto.OrderRequestEvent;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Service;
//
//@Service
//@Slf4j
//public class KafkaConsumerService {
//
//    @KafkaListener (topics = "my_topic", groupId = "zordan")
//    public void consume(OrderRequestEvent message){
//        log.info("Consumed Message: {}",message);
//    }
//}
