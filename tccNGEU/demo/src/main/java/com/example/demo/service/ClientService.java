package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Client;

@Service
public class ClientService {

    private List<Client> clients = new ArrayList<>();

    public ClientService() {
        clients.add(new Client(1L, "João", 20, 50, "Silver"));
        clients.add(new Client(2L, "Maria", 5, 10, "Bronze"));
    }

    public List<Client> getAllClients() {
        return clients;
    }

    public void addClient(Client client) {
        client.setLevel(calculateLevel(client.getPoints()));
        clients.add(client);
    }

    // Lógica de gamificação
    private String calculateLevel(int points) {
        if (points >= 100) return "Gold";
        if (points >= 50) return "Silver";
        return "Bronze";
    }
}