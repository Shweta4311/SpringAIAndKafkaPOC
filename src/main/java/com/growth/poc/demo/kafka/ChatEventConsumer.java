package com.growth.poc.demo.kafka;

import com.growth.poc.demo.event.ChatEvent;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ChatEventConsumer {

    @KafkaListener(topics = "chat-events", groupId = "chat-group")
    public void consumeOne(ChatEvent event) {
        System.out.println("ChatEventConsumerOne: " + event.getMessage());
    }

}