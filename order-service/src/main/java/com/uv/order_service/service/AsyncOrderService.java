package com.uv.order_service.service;

import com.uv.order_service.config.RabbitMQConfig;
import com.uv.order_service.dto.OrderCreateEvent;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AsyncOrderService {
    private final RabbitTemplate rabbitTemplate;

    public String directInventory(OrderCreateEvent event) {
        CorrelationData correlationData = new CorrelationData("inventory-correlation-id-1");
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.DIRECT_EXCHANGE,
                RabbitMQConfig.INVENTORY_ROUTING_KEY,
                event,
                correlationData
        );
        correlationData.getFuture().whenComplete((result, exception) -> {
            if (exception != null) {
                System.err.println("Error occurred while sending message to Inventory: " + exception.getMessage());
            } else if(result.ack()) {
                System.out.println("Message confirmed by rabbitMQ");
            }
        });
        return "Message sent to Inventory using Direct Exchange";
    }

    public String directNotifications(OrderCreateEvent event) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.DIRECT_EXCHANGE,
                RabbitMQConfig.NOTIFICATION_ROUTING_KEY,
                event
        );
        return "Message sent to Notifications using Direct Exchange";
    }

    public String topicCreated(OrderCreateEvent event) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.TOPIC_EXCHANGE,
                "order.create",
                event
        );
            return "Order created event sent using topic exchange";
    }

    public String topicPaymentFailed(OrderCreateEvent event) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.TOPIC_EXCHANGE,
                "order.payment.failed",
                event
        );
        return "Order payment failed event sent using Topic Exchange";
    }

    public String fanout(OrderCreateEvent event) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.FANOUT_EXCHANGE,
                "",
                event
        );
        return "Message sent to all queues using Fanout Exchange";
    }

    public String headers(String department, OrderCreateEvent event) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.HEADERS_EXCHANGE,
                "",
                event,
                message -> {
                    message.getMessageProperties()
                            .setHeader("department", department);
                    return message;
                }
        );
        return "Message sent to Headers Exchange with department header";
    }
}
