package com.example.rabbitmq_tutorial.producer;

import com.example.rabbitmq_tutorial.dto.UserDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class rabbitmqJsonProducer {


    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;

    @Value("${rabbitmq.json.routing.key}")
    private String routingKey;

    private final RabbitTemplate rabbitTemplate;

    public void sendJsonMessage(UserDto userDto) {
        rabbitTemplate.convertAndSend(exchangeName, routingKey, userDto);
        log.info("Publishing JSON message to exchange={}, routingKey={}, payload={}", exchangeName, routingKey, userDto);
    }


}
