package com.uv.order_service.service;

import com.uv.order_service.config.RabbitMQConfig;
import com.uv.order_service.dto.OrderCreateEvent;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AsyncOrderService {
    private final RabbitTemplate rabbitTemplate;

    public String placeOrder(Long productId) {
        OrderCreateEvent orderCreateEvent = new OrderCreateEvent(1L, 1L, productId, 10);
        rabbitTemplate.convertAndSend(RabbitMQConfig.ORDERS_EXCHANGE, RabbitMQConfig.NOTIFICATION_ROUTING_KEY, orderCreateEvent);
        return "Order placed successfully";
    }
}
