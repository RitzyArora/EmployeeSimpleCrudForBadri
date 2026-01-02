package com.example.ProducerJms.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {
    @Autowired
    JmsTemplate jmsTemplate;
    public void sendMessage(String message)
    {
        jmsTemplate.convertAndSend("order.queue",message);
        System.out.println("Sent "+message);
    }
}
