package com.example.OrderServiceRabbitMq.Service;

import com.example.OrderServiceRabbitMq.Config.RabbitMQConfig;
import com.example.OrderServiceRabbitMq.Dto.Order;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ConfirmationListener {
@RabbitListener(queues = RabbitMQConfig.CONFIRMATION_QUEUE)
public void handleConfirmation(Order order)
{
    System.out.println("Confirmation received for order :"+order.getOrderId()+" |Status :"+order.getStatus());
}
}
