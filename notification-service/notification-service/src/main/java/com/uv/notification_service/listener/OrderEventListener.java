package com.uv.notification_service.listener;

import com.uv.notification_service.dto.OrderCreateEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    // ================= DIRECT EXCHANGE =================
    @RabbitListener(queues = "direct.notification.queue")
    public void directOrderListener(OrderCreateEvent event) {

        System.out.println(
                "NOTIFICATION | DIRECT EXCHANGE | " + event
        );
    }

    // ================= TOPIC EXCHANGE =================
    @RabbitListener(queues = "topic.notification.queue")
    public void topicOrderListener(OrderCreateEvent event) {

        System.out.println(
                "NOTIFICATION | TOPIC EXCHANGE | " + event
        );
    }

    // ================= FANOUT EXCHANGE =================
    @RabbitListener(queues = "fanout.notification.queue")
    public void fanoutOrderListener(OrderCreateEvent event) {

        System.out.println(
                "NOTIFICATION | FANOUT EXCHANGE | " + event
        );
    }

    // ================= HEADERS EXCHANGE =================
    @RabbitListener(queues = "headers.notification.queue")
    public void headersOrderListener(OrderCreateEvent event) {

        System.out.println(
                "NOTIFICATION | HEADERS EXCHANGE | " + event
        );
    }
}
