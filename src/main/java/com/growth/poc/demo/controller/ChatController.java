package com.growth.poc.demo.controller;

import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    private final ChatClient chatClientWithMemory;

    public ChatController(ChatClient chatClient, @Qualifier("chatClientWithMemory") ChatClient chatClientWithMemory) {
        this.chatClient = chatClient;
        this.chatClientWithMemory = chatClientWithMemory;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return chatClient.
                prompt().
                user(message).
                call().
                content();
    }

    @GetMapping("/chatWithMemory")
    public String chatWithMemory(@RequestParam String message, @RequestParam String userName) {
        return chatClientWithMemory.
                prompt().
                advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, userName)).
                user(message).
                call().
                content();
    }


}
