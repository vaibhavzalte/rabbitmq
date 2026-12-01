package com.uv.notification_service.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Exchanges
    @Bean
    DirectExchange directExchange() {
        return new DirectExchange("orders.direct.exchange");
    }

    @Bean
    TopicExchange topicExchange() {
        return new TopicExchange("orders.topic.exchange");
    }

    @Bean
    FanoutExchange fanoutExchange() {
        return new FanoutExchange("orders.fanout.exchange");
    }

    @Bean
    HeadersExchange headersExchange() {
        return new HeadersExchange("orders.headers.exchange");
    }

    // Queues

    @Bean
    Queue directNotificationQueue() {
        return new Queue("direct.notification.queue", true);
    }

    @Bean
    Queue topicNotificationQueue() {
        return new Queue("topic.notification.queue", true);
    }

    @Bean
    Queue fanoutNotificationQueue() {
        return new Queue("fanout.notification.queue", true);
    }

    @Bean
    Queue headersNotificationQueue() {
        return new Queue("headers.notification.queue", true);
    }

    // Bindings

    @Bean
    Binding directNotificationBinding() {
        return BindingBuilder
                .bind(directNotificationQueue())
                .to(directExchange())
                .with("notification.order");
    }

    @Bean
    Binding topicNotificationBinding() {
        return BindingBuilder
                .bind(topicNotificationQueue())
                .to(topicExchange())
                .with("order.#");
    }

    @Bean
    Binding fanoutNotificationBinding() {
        return BindingBuilder
                .bind(fanoutNotificationQueue())
                .to(fanoutExchange());
    }

    @Bean
    Binding headersNotificationBinding() {
        return BindingBuilder
                .bind(headersNotificationQueue())
                .to(headersExchange())
                .where("department")
                .matches("notification");
    }

    // JSON Converter

    @Bean
    MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
