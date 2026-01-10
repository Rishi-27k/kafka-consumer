package com.kafka.consumer.controller;

import com.kafka.consumer.model.Employee;
import com.kafka.consumer.service.KafkaConsumerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private KafkaConsumerService kafkaConsumerService;

    @GetMapping("/subscribe")
    public List<Employee> consumeMessage(){
        return kafkaConsumerService.getMessages();
    }
}
