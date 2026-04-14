package com.example.restApi.config;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class RabbitMqConfig {
    public static final String NOTE_QUEUE="noteQueue";

            @Value("${spring.rabbitmq.queue}")
            private String queueName;

            @Value("${spring.rabbitmq.exchange}")
            private String exchange;

            @Bean
            public Queue queue() {
                return new Queue(queueName, true);
            }

            @Bean
            public TopicExchange exchange() {
                return new TopicExchange(exchange);
            }

            @Bean
            public Binding binding(Queue queue, TopicExchange exchange) {
                return BindingBuilder.bind(queue).to(exchange).with(queueName);
            }

            @Bean
            public MessageConverter jsonMessageConverter() {
                return new Jackson2JsonMessageConverter();
            }

            @Bean
            public AmqpTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
                final RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
                rabbitTemplate.setMessageConverter(jsonMessageConverter());
                return rabbitTemplate;


            }
    @Bean
    public Queue noteQueue(){
        return new Queue(NOTE_QUEUE,false);}

}
