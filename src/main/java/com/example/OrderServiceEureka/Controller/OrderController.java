package com.example.OrderServiceEureka.Controller;

import com.example.OrderServiceEureka.Dto.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    WebClient.Builder webClientBuilder;

    @GetMapping("/user/{id}")
    public Mono<User> getUserForOrder(@PathVariable Long id)
    {
        return webClientBuilder.build()
                .get()
                .uri("http://user-service/api/users/{id}",id)
                .retrieve()
                .bodyToMono(User.class);
    }
}
