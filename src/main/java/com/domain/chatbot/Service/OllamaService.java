package com.domain.chatbot.Service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class OllamaService {

    private final ChatClient chatClient;

    public OllamaService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String chat(String message) {

        return chatClient.prompt()
                .user(message)
                .call()
                .content();

    }

}