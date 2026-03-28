package com.growth.poc.demo.controller;

import com.growth.poc.demo.event.ChatEvent;
import com.growth.poc.demo.kafka.ChatEventProducer;
import com.growth.poc.demo.service.RagService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
public class RagController {

    private final RagService ragService;

    @Autowired
    private ChatEventProducer producer;

    public RagController(RagService ragService) {
        this.ragService = ragService;
    }

//    @GetMapping("/ask")
//    public String ask(@RequestParam String question) {
//        return ragService.ask(question);
//    }

    @GetMapping("/ask")
    public String ask(@RequestParam String question, @RequestParam String userId) {

        // 1. Existing synchronous flow
        String response = ragService.ask(question, userId);

        // 2. Kafka event (NEW)
        ChatEvent event = new ChatEvent();
        event.setMessage(question);
        event.setResponse(response);
        event.setUserId(userId);
        producer.send(event);
        return response;
    }


    @PostMapping("/ingest")
    public String ingest(@RequestBody String content) {
        ragService.ingest(content);
        return "Success!";
    }


    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, String>> upload(@RequestParam("file") MultipartFile file) throws IOException {

        ragService.uploadDocument(file);

        return ResponseEntity.ok(Map.of("message", "File uploaded and processed successfully"));
    }
}