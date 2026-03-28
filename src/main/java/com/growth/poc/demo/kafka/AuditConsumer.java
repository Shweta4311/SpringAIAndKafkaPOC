package com.growth.poc.demo.kafka;

import com.growth.poc.demo.event.ChatEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AuditConsumer {

    @KafkaListener(topics = "chat-events", groupId = "audit-group")
    public void consume(ChatEvent event) {
        System.out.println("Audit: " + event.getMessage());
    }
}