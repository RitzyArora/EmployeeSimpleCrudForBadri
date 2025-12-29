package com.example.OrderServiceRabbitMq.Service;

import com.example.OrderServiceRabbitMq.Config.RabbitMQConfig;
import com.example.OrderServiceRabbitMq.Dto.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    @Autowired
    RabbitTemplate rabbitTemplate;

    public void placeOrder(Order order)
    {
        order.setStatus("CREATED");
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ORDER_ROUTING_KEY,
                order
        );
        System.out.println("Order Placed :"+order.getOrderId());
    }
}
