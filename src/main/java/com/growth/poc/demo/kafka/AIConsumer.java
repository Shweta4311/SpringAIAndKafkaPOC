package com.growth.poc.demo.kafka;

import com.growth.poc.demo.event.ChatEvent;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AIConsumer {

    @Autowired
    @Qualifier("chatClientWithMemory")
    private ChatClient chatClient;

//    @KafkaListener(topics = "chat-events", groupId = "ai-group")
//    public void consume(ChatEvent event) {
//        System.out.println("AI processing: " + event.getMessage());
//    }

    @KafkaListener(topics = "chat-events", groupId = "ai-group")
    public void aiConsumer(ChatEvent event) {

        String response = chatClient
                .prompt()
                .user(event.getMessage())
                .advisors(a -> a.param("chat_memory_conversation_id", event.getUserId()))
                .call()
                .content();

        System.out.println("AI Response: " + response);
    }
}
