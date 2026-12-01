package com.uv.inventory_service.listener;

import com.uv.inventory_service.dto.OrderCreateEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    // ================= DIRECT EXCHANGE =================
    @RabbitListener(queues = "direct.inventory.queue")
    public void directOrderListener(OrderCreateEvent event) {

        System.out.println(
                "INVENTORY | DIRECT EXCHANGE | " + event
        );
    }

    // ================= TOPIC EXCHANGE =================
    @RabbitListener(queues = "topic.inventory.queue")
    public void topicOrderListener(OrderCreateEvent event) {

        System.out.println(
                "INVENTORY | TOPIC EXCHANGE | " + event
        );
    }

    // ================= FANOUT EXCHANGE =================
    @RabbitListener(queues = "fanout.inventory.queue")
    public void fanoutOrderListener(OrderCreateEvent event) {

        System.out.println(
                "INVENTORY | FANOUT EXCHANGE | " + event
        );
    }

    // ================= HEADERS EXCHANGE =================
    @RabbitListener(queues = "headers.inventory.queue")
    public void headersOrderListener(OrderCreateEvent event) {

        System.out.println(
                "INVENTORY | HEADERS EXCHANGE | " + event
        );
    }
}
