package com.example.rabbitmq_tutorial.controller;


import com.example.rabbitmq_tutorial.producer.rabbitmqProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
public class MessageController {

    private final rabbitmqProducer producer;

    @PostMapping
    public String publishMessage(@RequestBody String message) {
        log.info("Received REST request to publish message");
        producer.sendMessage(message);
        return "Message sent to RabbitMQ successfully";
    }


}
