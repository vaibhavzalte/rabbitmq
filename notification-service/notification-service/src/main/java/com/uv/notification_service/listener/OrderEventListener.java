package com.uv.notification_service.listener;

import com.uv.notification_service.dto.OrderCreateEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    @RabbitListener(queues = "notification.orders.queue")
    public void handleOrderEvent(OrderCreateEvent orderEvent) {
        // Process the order event and send notification
        System.out.println("Received order event: " + orderEvent);
    }
}
