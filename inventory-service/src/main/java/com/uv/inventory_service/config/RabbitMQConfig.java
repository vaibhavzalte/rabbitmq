package com.uv.inventory_service.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.HeadersExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class RabbitMQConfig {

    // Exchange names
    private static final String DIRECT_EXCHANGE = "orders.direct.exchange";
    private static final String TOPIC_EXCHANGE = "orders.topic.exchange";
    private static final String FANOUT_EXCHANGE = "orders.fanout.exchange";
    private static final String HEADERS_EXCHANGE = "orders.headers.exchange";

    // Queue names
    private static final String DIRECT_INVENTORY_QUEUE = "direct.inventory.queue";
    private static final String TOPIC_INVENTORY_QUEUE = "topic.inventory.queue";
    private static final String FANOUT_INVENTORY_QUEUE = "fanout.inventory.queue";
    private static final String HEADERS_INVENTORY_QUEUE = "headers.inventory.queue";

    // Exchanges

    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange(DIRECT_EXCHANGE);
    }

    @Bean
    public TopicExchange topicExchange() {
        return new TopicExchange(TOPIC_EXCHANGE);
    }

    @Bean
    public FanoutExchange fanoutExchange() {
        return new FanoutExchange(FANOUT_EXCHANGE);
    }

    @Bean
    public HeadersExchange headersExchange() {
        return new HeadersExchange(HEADERS_EXCHANGE);
    }

    // Queues

    @Bean
    public Queue directInventoryQueue() {
        return new Queue(DIRECT_INVENTORY_QUEUE, true);
    }

    @Bean
    public Queue topicInventoryQueue() {
        return new Queue(TOPIC_INVENTORY_QUEUE, true);
    }

    @Bean
    public Queue fanoutInventoryQueue() {
        return new Queue(FANOUT_INVENTORY_QUEUE, true);
    }

    @Bean
    public Queue headersInventoryQueue() {
        return new Queue(HEADERS_INVENTORY_QUEUE, true);
    }

    // Bindings

    @Bean
    public Binding directInventoryBinding() {
        return BindingBuilder
                .bind(directInventoryQueue())
                .to(directExchange())
                .with("inventory.order");
    }

    @Bean
    public Binding topicInventoryBinding() {
        return BindingBuilder
                .bind(topicInventoryQueue())
                .to(topicExchange())
                .with("order.*");
    }

    @Bean
    public Binding fanoutInventoryBinding() {
        return BindingBuilder
                .bind(fanoutInventoryQueue())
                .to(fanoutExchange());
    }

    @Bean
    public Binding headersInventoryBinding() {
        return BindingBuilder
                .bind(headersInventoryQueue())
                .to(headersExchange())
                .whereAll(Map.of("department", "inventory"))
                .match();
    }

    // JSON Message Converter

    @Bean
    public JacksonJsonMessageConverter jacksonJsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}