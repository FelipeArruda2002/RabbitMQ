package com.felipe.arruda.producer_service.rabbitmq.service;

import com.felipe.arruda.producer_service.rabbitmq.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    private final RabbitTemplate rabbitTemplate;

    public HelloWorldService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void produceMessage() {
        String message = "Hello World!!";

        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.BINDING_KEY, message);
    }

}