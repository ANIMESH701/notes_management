package com.example.restApi.service;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import static com.example.restApi.config.RabbitMqConfig.NOTE_QUEUE;

@Service
public class NoteMessageSender {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    public void sendNoteMessage(String message){
        rabbitTemplate.convertAndSend("my-exchange",NOTE_QUEUE,message);
        System.out.println("Sent Message"+message);
    }
}

