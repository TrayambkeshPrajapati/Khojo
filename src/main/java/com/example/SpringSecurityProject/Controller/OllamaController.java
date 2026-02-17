package com.example.SpringSecurityProject.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OllamaController {
    private OllamaChatModel client;

    public OllamaController(OllamaChatModel client){
        this.client = client;
    }
    @GetMapping("/ollama/{message}")
    public ResponseEntity<String> callOllama(@PathVariable String message){
        String response = client.call(message);
        return ResponseEntity.ok(response);
    }
}
