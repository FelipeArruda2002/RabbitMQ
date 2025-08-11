package com.felipe.arruda.producer_service.rabbitmq.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "hello-world.direct";
    public static final String QUEUE_NAME = "hello-world.log";
    public static final String BINDING_KEY = "hello-world.log";

    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange(EXCHANGE_NAME, false, false);
    }

    @Bean
    public Queue queue() {
        return new Queue(QUEUE_NAME, false, false, false);
    }

    @Bean
    public Binding binding() {
        return BindingBuilder
                .bind(queue())
                .to(directExchange())
                .with(BINDING_KEY);
    }

}