package com.aispring.LearnSpringAI.controller;

import com.aispring.LearnSpringAI.service.ChatClientService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ai")
public class ChatClientController {

    @Autowired
    private ChatClientService chatClientService;

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return chatClientService.chatWithOpenAI(message);
    }
}
