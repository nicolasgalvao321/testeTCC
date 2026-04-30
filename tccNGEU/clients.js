const API_URL = "http://localhost:8080";

// 🔄 Carregar clientes
function loadClients() {
    fetch(API_URL + "/clients")
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById("clientList");
            list.innerHTML = ""; // limpa antes de recarregar

            data.forEach(client => {
                const li = document.createElement("li");

                li.innerHTML = `
                    <strong>${client.name}</strong> 
                    | Points: ${client.points}
                    | Level: ${client.level}
                    <button onclick="generateMessage(${client.id})">
                        AI Message
                    </button>
                `;

                list.appendChild(li);
            });
        });
}

// 🤖 Gerar mensagem da IA
function generateMessage(id) {
    fetch(API_URL + "/ai/messages/" + id)
        .then(res => res.text())
        .then(data => {
            document.getElementById("message").innerText = data;
        });
}

// ➕ Adicionar cliente
function addClient() {
    const name = document.getElementById("name").value;
    const days = document.getElementById("days").value;

    const client = {
        id: Date.now(),
        name: name,
        lastVisitDays: parseInt(days),
        points: 0
    };

    fetch(API_URL + "/clients", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(client)
    })
    .then(() => {
        loadClients(); // atualiza lista sem reload
    });
}

// 📅 Criar agendamento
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
        alert("Appointment created! +10 points 🎉");
        loadClients(); // atualiza pontos automaticamente
    });
}

// 🚀 Inicializar ao abrir a página
window.onload = loadClients;