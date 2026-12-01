package com.uv.order_service.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    //  ================= DIRECT EXCHANGE =================
    public static final String DIRECT_EXCHANGE = "orders.direct.exchange";

    public static final String DIRECT_INVENTORY_QUEUE = "direct.inventory.queue";
    public static final String DIRECT_NOTIFICATION_QUEUE = "direct.notification.queue";

    public static final String INVENTORY_ROUTING_KEY = "inventory.order";
    public static final String NOTIFICATION_ROUTING_KEY = "notification.order";

    //  ================= TOPIC EXCHANGE =================
    public static final String TOPIC_EXCHANGE = "orders.topic.exchange";

    public static final String TOPIC_INVENTORY_QUEUE = "topic.inventory.queue";
    public static final String TOPIC_NOTIFICATION_QUEUE = "topic.notification.queue";

    // ================= FANOUT EXCHANGE =================
    public static final String FANOUT_EXCHANGE = "orders.fanout.exchange";

    public static final String FANOUT_INVENTORY_QUEUE = "fanout.inventory.queue";
    public static final String FANOUT_NOTIFICATION_QUEUE = "fanout.notification.queue";

    // ================= HEADERS EXCHANGE =================
    public static final String HEADERS_EXCHANGE = "orders.headers.exchange";

    public static final String HEADERS_INVENTORY_QUEUE = "headers.inventory.queue";
    public static final String HEADERS_NOTIFICATION_QUEUE = "headers.notification.queue";

    // ================= EXCHANGES =================
    @Bean
    DirectExchange directExchange() {
        return new DirectExchange(DIRECT_EXCHANGE);
    }

    @Bean
    TopicExchange topicExchange() {
        return new TopicExchange(TOPIC_EXCHANGE);
    }

    @Bean
    FanoutExchange fanoutExchange() {
        return new FanoutExchange(FANOUT_EXCHANGE);
    }

    @Bean
    HeadersExchange headersExchange() {
        return new HeadersExchange(HEADERS_EXCHANGE);
    }

    // ================= DIRECT QUEUES =================

    @Bean
    Queue directInventoryQueue() {
        return new Queue(DIRECT_INVENTORY_QUEUE, true);
    }
    @Bean
    Queue directNotificationQueue() {
        return new Queue(DIRECT_NOTIFICATION_QUEUE, true);
    }

    // ================= TOPIC QUEUES =================
    @Bean
    Queue topicInventoryQueue() {
        return new Queue(TOPIC_INVENTORY_QUEUE, true);
    }

    @Bean
    Queue topicNotificationQueue() {
        return new Queue(TOPIC_NOTIFICATION_QUEUE, true);
    }

    // ================= FANOUT QUEUES =================
    @Bean
    Queue fanoutInventoryQueue() {
        return new Queue(FANOUT_INVENTORY_QUEUE, true);
    }

    @Bean
    Queue fanoutNotificationQueue() {
        return new Queue(FANOUT_NOTIFICATION_QUEUE, true);
    }

    // ================= HEADERS QUEUES =================
    @Bean
    Queue headersInventoryQueue() {
        return new Queue(HEADERS_INVENTORY_QUEUE, true);
    }

    @Bean
    Queue headersNotificationQueue() {
        return new Queue(HEADERS_NOTIFICATION_QUEUE, true);
    }

    // ================= DIRECT BINDINGS =================
    @Bean
    Binding directInventoryBinding() {
        return BindingBuilder
                .bind(directInventoryQueue())
                .to(directExchange())
                .with(INVENTORY_ROUTING_KEY);
    }
    @Bean
    Binding directNotificationBinding() {
        return BindingBuilder
                .bind(directNotificationQueue()).
                to(directExchange())
                .with(NOTIFICATION_ROUTING_KEY);
    }

    // ================= TOPIC BINDINGS =================
    @Bean
    Binding topicInventoryBinding() {
        return BindingBuilder
                .bind(topicInventoryQueue())
                .to(topicExchange())
                .with("order.*");
    }

    @Bean
    Binding topicNotificationBinding() {
        return BindingBuilder
                .bind(topicNotificationQueue())
                .to(topicExchange())
                .with("order.#");
    }

    // ================= FANOUT BINDINGS =================
    @Bean
    Binding fanoutInventoryBinding() {
        return BindingBuilder
                .bind(fanoutInventoryQueue())
                .to(fanoutExchange());
    }

    @Bean
    Binding fanoutNotificationBinding() {
        return BindingBuilder
                .bind(fanoutNotificationQueue())
                .to(fanoutExchange());
    }
    // ================= HEADERS BINDINGS =================

    @Bean
    Binding headersInventoryBinding() {
        return BindingBuilder
                .bind(headersInventoryQueue())
                .to(headersExchange())
                .where("department")
                .matches("inventory");
    }

    @Bean
    Binding headersNotificationBinding() {
        return BindingBuilder
                .bind(headersNotificationQueue())
                .to(headersExchange())
                .where("department")
                .matches("notification");
    }

    // JSON Convertor
    @Bean
    MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
