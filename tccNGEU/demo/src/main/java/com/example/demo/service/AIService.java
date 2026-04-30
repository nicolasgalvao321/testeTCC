package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.model.Client;

@Service
public class AIService {

    public String generateMessage(Client client) {
        if (client.getLastVisitDays() >= 15) {
            return "We miss you! Book your next appointment and earn bonus points!";
        } else {
            return "Thanks for being a loyal customer!";
        }
    }
}