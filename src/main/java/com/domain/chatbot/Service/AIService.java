package com.domain.chatbot.Service;

//import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class AIService {

   /*  for OpenAI
    private final ChatClient chatClient;


    public AIService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String chat(String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }*/


    //for ollama

    private final RestTemplate restTemplate = new RestTemplate();

    public String chat(String message) {

        String url = "http://localhost:11434/api/generate";

        Map<String, Object> request = new HashMap<>();
        request.put("model", "llama3");
        request.put("prompt", message);
        request.put("stream", false);

        Map response = restTemplate.postForObject(url, request, Map.class);

        return response.get("response").toString();
    }
}