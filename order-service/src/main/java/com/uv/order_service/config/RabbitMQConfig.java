package com.uv.order_service.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String ORDERS_EXCHANGE = "orders.exchange";

    public static final String INVENTORY_QUEUE = "inventory.orders.queue";
    public static final String INVENTORY_ROUTING_KEY = "inventory.orders.routing.key";

    public static final String NOTIFICATION_QUEUE = "notification.orders.queue";
    public static final String NOTIFICATION_ROUTING_KEY = "notification.orders.routing.key";

    @Bean
    DirectExchange ordersExchange() {
        return new DirectExchange(ORDERS_EXCHANGE);
    }

    @Bean
    Queue inventoryQueue() {
        return new Queue(INVENTORY_QUEUE);
    }

    @Bean
    Queue notificationQueue() {
        return new Queue(NOTIFICATION_QUEUE);
    }

    @Bean
    Binding inventoryBinding(){
        return BindingBuilder
                .bind(inventoryQueue())
                .to(ordersExchange())
                .with(INVENTORY_ROUTING_KEY);
    }

    @Bean
    Binding notificationBinding() {
        return BindingBuilder
                .bind(notificationQueue()).
                to(ordersExchange())
                .with(NOTIFICATION_ROUTING_KEY);
    }


    @Bean
    MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
