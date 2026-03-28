package com.growth.poc.demo.kafka;

import com.growth.poc.demo.event.ChatEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsConsumer {

    @KafkaListener(topics = "chat-events", groupId = "analytics-group")
    public void consume(ChatEvent event) {
        System.out.println("Analytics: " + event.getMessage());
    }
}
