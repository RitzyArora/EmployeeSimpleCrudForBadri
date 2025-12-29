package com.example.OrderServiceRabbitMq.Config;




import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

@Configuration
public class RabbitMQConfig {
    public static final String ORDER_QUEUE="orderQueue";
    public static final String CONFIRMATION_QUEUE="confirmationQueue";
    public static final String EXCHANGE="orderExchange";
    public static final String ORDER_ROUTING_KEY="order.created";
    public static final String CONFIRMATION_ROUTING_KEY="order.confirmed";

    @Bean
    public Queue orderQueue()
    {
        return new Queue(ORDER_QUEUE,false);
    }

    @Bean
    public Queue confirmationQueue()
    {
        return new Queue(CONFIRMATION_QUEUE,false);
    }

    @Bean
    public TopicExchange exchange()
    {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Binding orderBinding(Queue orderQueue,TopicExchange exchange)
    {
        return BindingBuilder.bind(orderQueue).to(exchange).with(ORDER_ROUTING_KEY);
    }

    @Bean
    public Binding confirmationBinding(Queue confirmationQueue,TopicExchange exchange)
    {
        return BindingBuilder.bind(confirmationQueue).to(exchange).with(CONFIRMATION_ROUTING_KEY);
    }

    @Bean
    public JacksonJsonMessageConverter jackson2JsonMessageConverter()
    {
        return new JacksonJsonMessageConverter();
    }


    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory)
    {
        RabbitTemplate rabbitTemplate=new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jackson2JsonMessageConverter());
        return rabbitTemplate;
    }


}

