package com.example.ConfirmationService.Service;

import com.example.ConfirmationService.Config.RabbitMQConfig;
import com.example.ConfirmationService.Dto.Order;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderProcessor {
    @Autowired
    RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = RabbitMQConfig.ORDER_QUEUE)
    public void processOrder(Order order)
    {
        System.out.println("Processing order "+order.getOrderId());

        try
        {
            Thread.sleep(2000);
        }
        catch(InterruptedException ig){}
        order.setStatus("CONFIRMED");

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.CONFIRMATION_ROUTING_KEY,
                order
        );
        System.out.println("Order Confirmed :"+order.getOrderId());
    }
}
