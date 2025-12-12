package com.example.rabbitmq_tutorial.controller;

import com.example.rabbitmq_tutorial.dto.UserDto;
import com.example.rabbitmq_tutorial.producer.rabbitmqJsonProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
public class JsonMessageController {

    private final rabbitmqJsonProducer jsonProducer;

    @PostMapping("/json")
    public ResponseEntity<String> sendJsonMessage(@RequestBody UserDto userDto) {
        log.info("Received REST request to publish message");
        jsonProducer.sendJsonMessage(userDto);
        return ResponseEntity.ok("JSON message sent to RabbitMQ successfully!");
    }
}
