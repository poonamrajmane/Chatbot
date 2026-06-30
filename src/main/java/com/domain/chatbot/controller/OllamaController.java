package com.domain.chatbot.controller;

import com.domain.chatbot.Service.OllamaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OllamaController {

    private final OllamaService service;

    public OllamaController(OllamaService service) {
        this.service = service;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {

        return service.chat(message);

    }

}