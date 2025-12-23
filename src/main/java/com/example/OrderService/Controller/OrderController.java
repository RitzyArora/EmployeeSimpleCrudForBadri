package com.example.OrderService.Controller;

import com.example.OrderService.Entity.Order;
import com.example.OrderService.Entity.ProductResponse;
import com.example.OrderService.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("api/orders")
public class OrderController {
    @Autowired
    OrderRepository orderRepository;

    private final RestTemplate restTemplate=new RestTemplate();

    @PostMapping
    public Order createOrder(@RequestBody Order order)
    {
        String productServiceUrl="http://localhost:8081/api/products/"+order.getProductId();
        ProductResponse product=restTemplate.getForObject(productServiceUrl, ProductResponse.class);
        order.setTotalAmount(product.getPrice()*order.getQuantity());
        return orderRepository.save(order);


    }
}
