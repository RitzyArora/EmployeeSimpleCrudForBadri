package com.example.ProducerJms.Controller;

import com.example.ProducerJms.Service.MessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/producer")
public class ProducerController {
@Autowired
    MessageProducer messageProducer;

@GetMapping("/send")
    public String send(@RequestParam String message)
{
    messageProducer.sendMessage(message);
    return "Message sent";
}
}
