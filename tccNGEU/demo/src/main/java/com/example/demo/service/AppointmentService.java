package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Appointment;
import com.example.demo.model.Client;

@Service
public class AppointmentService {

    private List<Appointment> appointments = new ArrayList<>();
    private final ClientService clientService;

    // 🔥 CONSTRUTOR CORRETO (injeção do Spring)
    public AppointmentService(ClientService clientService) {
        this.clientService = clientService;
    }

    public List<Appointment> getAll() {
        return appointments;
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);

        // Buscar cliente
        Client client = clientService.getAllClients()
                .stream()
                .filter(c -> c.getId().equals(appointment.getClientId()))
                .findFirst()
                .orElse(null);

        if (client != null) {
            // Adiciona pontos
            int newPoints = client.getPoints() + 10;
            client.setPoints(newPoints);

            // Atualiza nível
            if (newPoints >= 100) {
                client.setLevel("Gold");
            } else if (newPoints >= 50) {
                client.setLevel("Silver");
            } else {
                client.setLevel("Bronze");
            }
        }
    }
}