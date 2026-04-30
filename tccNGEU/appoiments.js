const API_URL = "http://localhost:8080";

// Criar agendamento
function createAppointment() {
    const clientId = document.getElementById("clientId").value;
    const date = document.getElementById("date").value;

    const appointment = {
        id: Date.now(),
        clientId: parseInt(clientId),
        date: date
    };

    fetch(API_URL + "/appointments", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(appointment)
    })
    .then(() => {
        loadAppointments();
    });
}

// Listar agendamentos
function loadAppointments() {
    fetch(API_URL + "/appointments")
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById("appointmentList");
            list.innerHTML = "";

            data.forEach(a => {
                const li = document.createElement("li");
                li.innerText = `Client ID: ${a.clientId} | Date: ${a.date}`;
                list.appendChild(li);
            });
        });
}

window.onload = loadAppointments;