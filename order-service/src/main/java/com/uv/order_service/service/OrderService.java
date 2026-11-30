package com.uv.order_service.service;

import com.uv.order_service.entity.OrderEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OrderService {

    private final AsyncOrderService asyncOrderService;

    public void createOrder(OrderEntity order) {
        asyncOrderService.placeOrder(order.getOrderId());
    }
}
