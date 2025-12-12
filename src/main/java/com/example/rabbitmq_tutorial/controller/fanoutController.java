package com.example.rabbitmq_tutorial.controller;

import com.example.rabbitmq_tutorial.producer.rabbitmqProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/messages")
public class fanoutController {

    private final rabbitmqProducer producer;

    @PostMapping("/fanout")
    public String publishFanoutMessage(@RequestBody String message) {
        log.info("Received REST request to publish fanout message");
        producer.sendFanoutMessage(message);
        return "Fanout message sent to RabbitMQ successfully";
    }
}
