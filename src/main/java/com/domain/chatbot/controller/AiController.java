package com.domain.chatbot.controller;

import com.domain.chatbot.Service.AIService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/aicontroller")
public class AiController {
/*
    private final AIService aiService;

    public AiController(AIService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String msg) {
        return aiService.chat(msg);
    }*/


    private final AIService service;

    public AiController(AIService service) {
        this.service = service;
    }

    //GetMapping("/chat")
  /*  public String chat(@RequestParam String message) {
        return service.chat(message);
    }*/



}