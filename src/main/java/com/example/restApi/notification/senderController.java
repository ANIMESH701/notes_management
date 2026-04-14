package com.example.restApi.notification;

//package org.example.producerservice.controller;
import com.example.restApi.repository.NoteRepository;
import com.example.restApi.service.NoteMessageSender;
//import org.apache.logging.log4j.message.Message;
import org.springframework.amqp.core.Message;

import org.springframework.amqp.core.MessageBuilder;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

    @RestController
    public class senderController {

        @Autowired
        private NoteMessageSender noteMessageSender;
        @Autowired
        private NoteRepository noteRepository;
        @Autowired
        private RabbitTemplate rabbitTemplate;

        @Value("${spring.rabbitmq.exchange}")
        private String exchange;

        @Value("${spring.rabbitmq.routing-key}")
        private String routingKey;
/*
        @PostMapping("/send")
        public String sendMessage(@RequestBody Map<String, String> messageBody) {
            String content = messageBody.get("content");
            String sender = messageBody.get("sender");

            Message message = new Message() {
                @Override
                public String getFormattedMessage() {
                    return "";
                }

                @Override
                public Object[] getParameters() {
                    return new Object[0];
                }

                @Override
                public Throwable getThrowable() {
                    return null;
                }
            };



            rabbitTemplate.convertAndSend(exchange, routingKey, message);

            return "Message sent successfully!";
        }

*/

            @PostMapping("/sendDelayed")
            public String sendDelayedMessage(@RequestBody Map<String, Object> request) {
                String messageBody =request.get("message").toString();
                int delay =Integer.parseInt(request.get("delay").toString()); // delay in milliseconds

                Message message =MessageBuilder
                        .withBody(messageBody.getBytes())
                        .setContentType(MessageProperties.CONTENT_TYPE_TEXT_PLAIN)
                        .setDeliveryMode(MessageDeliveryMode.PERSISTENT)
                        .setHeader("x-delay", delay)
                        .build();

                rabbitTemplate.send(exchange, routingKey,message);
                return "Delayed message sent!";
            }
    }