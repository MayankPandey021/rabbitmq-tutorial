package com.example.rabbitmq_tutorial.consumer;

import com.example.rabbitmq_tutorial.dto.UserDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RabbitmqJsonConsumer {
//    @RabbitListener(queues = "${rabbitmq.json.queue.name}")
//    public void consumeJsonMessage(UserDto user) {
//        log.info("Received message from RabbitMQ: {}", user);
//
//        // Your processing logic here
//    }
}
