package com.uv.inventory_service.listener;

import com.uv.inventory_service.dto.OrderCreateEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    @RabbitListener(queues = "inventory.orders.queue")
    public void handleOrderEvent(OrderCreateEvent orderEvent) {
        System.out.println("Order receive for Inventory: " + orderEvent);
    }
}
