package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Client;
import com.example.demo.service.AIService;
import com.example.demo.service.ClientService;

@RestController
@RequestMapping("/ai")
public class AIController {

    private final ClientService clientService;
    private final AIService aiService;

    public AIController(ClientService clientService, AIService aiService) {
        this.clientService = clientService;
        this.aiService = aiService;
    }

    @GetMapping("/messages/{id}")
    public String getMessage(@PathVariable Long id) {

        Client client = clientService.getAllClients()
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (client == null) {
            return "Client not found";
        }

        return aiService.generateMessage(client);
    }
}