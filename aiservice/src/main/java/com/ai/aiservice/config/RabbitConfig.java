package com.ai.aiservice.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String QUEUE = "activity-queue";
    public static final String EXCHANGE = "activity-exchange";
    public static final String ROUTING_KEY = "activity.routing.key";

    @Bean
    public Queue activityQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean
    public DirectExchange activityExchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public Binding activityBinding(Queue activityQueue, DirectExchange exchange) {
        return BindingBuilder
                .bind(activityQueue)
                .to(exchange)
                .with(ROUTING_KEY);
    }

    // Converts messages to JSON automatically
    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }

    // Apply JSON converter to RabbitTemplate
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter());
        return template;
    }
}