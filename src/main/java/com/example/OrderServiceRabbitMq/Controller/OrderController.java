package com.example.OrderServiceRabbitMq.Controller;

import com.example.OrderServiceRabbitMq.Dto.Order;
import com.example.OrderServiceRabbitMq.Service.OrderProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("api/orders")
public class OrderController {
    @Autowired
    OrderProducer orderProducer;

    @PostMapping("/place")
    public String placeOrder(@RequestBody Order order)
    {
        order.setOrderId(UUID.randomUUID().toString());
        orderProducer.placeOrder(order);
        return "Order placed with ID :"+order.getOrderId();
    }
}
