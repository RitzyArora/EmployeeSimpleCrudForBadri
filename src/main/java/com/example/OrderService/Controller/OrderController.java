package com.example.OrderService.Controller;

import com.example.OrderService.Entity.Order;
import com.example.OrderService.Entity.ProductResponse;
import com.example.OrderService.Repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
@RequestMapping("api/orders")
public class OrderController {
    @Autowired
    OrderRepository orderRepository;

//    private final RestTemplate restTemplate=new RestTemplate();

    @Autowired
    WebClient webClient;

    private static final Logger logger=LoggerFactory.getLogger(OrderController.class);

    @PostMapping
//    public Order createOrder(@RequestBody Order order)
//    {
//        String productServiceUrl="http://localhost:8081/api/products/"+order.getProductId();
//        ProductResponse product=restTemplate.getForObject(productServiceUrl, ProductResponse.class);
//        order.setTotalAmount(product.getPrice()*order.getQuantity());
//        return orderRepository.save(order);
//
//
//    }

    public Order createOrder(@RequestBody Order order)
    {
        logger.info("Creating order for productId={}",order.getProductId());

       ProductResponse productResponse=webClient.get()
               .uri("http://localhost:8081/api/products/"+order.getProductId())
               .retrieve()
               .bodyToMono(ProductResponse.class)
               .block();
       order.setTotalAmount(productResponse.getPrice()*order.getQuantity());
       return orderRepository.save(order);


    }
}
