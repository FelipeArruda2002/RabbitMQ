package com.felipe.arruda.consumer_service.rabbitmq.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class HelloWorldConsumer {

    private static Logger logger = LoggerFactory.getLogger(HelloWorldConsumer.class);

    public static final String QUEUE_NAME = "hello-world.log";

    @RabbitListener(queues = {QUEUE_NAME})
    public void consumeMessage(String message) {
        logger.info("consumed message -> {}", message);
    }

}
