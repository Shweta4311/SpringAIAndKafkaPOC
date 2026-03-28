package com.growth.poc.demo.kafka;

import com.growth.poc.demo.event.ChatEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ChatEventProducer {

    @Autowired
    private KafkaTemplate<String, ChatEvent> kafkaTemplate;

    public void send(ChatEvent event) {
        System.out.println("Sending event: " + event.getMessage());
        kafkaTemplate.send("chat-events", event);
        System.out.println("✅ Event sent to Kafka: " + event.getMessage());
    }


}
