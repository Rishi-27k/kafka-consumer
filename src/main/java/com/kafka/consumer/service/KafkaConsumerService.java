package com.kafka.consumer.service;

import com.kafka.consumer.model.Employee;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class KafkaConsumerService {

    List<Employee> employees = new ArrayList<>();

    @KafkaListener(topics = "demo-topic12", groupId = "demo-group1")
    public void consume(Employee employee) {
        System.out.println("Consumed1 message: " + employee.toString());
        employees.add(employee);
    }

    @KafkaListener(topics = "demo-topic12", groupId = "demo-group2")
    public void consumer2(Employee employee) {
        System.out.println("Consumer2 message: " + employee.toString());
        employees.add(employee);
    }

    /*@KafkaListener(topics = "order-events", groupId = "demo-group3")
    public void consumerOrderId(Employee employee){
        System.out.println("ConsumerOrderId message: " + employee.toString());
        employees.add(employee);
    }*/

    /*@KafkaListener(topics = "demo-topic12", groupId = "demo-group4")
    public void consumer3(Employee employee) {
        System.out.println("Consumer2 message: " + employee.toString());
        employees.add(employee);
    }*/

    public List<Employee> getMessages() {
        return employees;
    }
}
