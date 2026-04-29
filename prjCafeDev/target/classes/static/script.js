document.addEventListener("DOMContentLoaded", () => {
    const formCliente = document.getElementById("formCliente");
    const formPedido = document.getElementById("formPedido");

    formCliente.addEventListener("submit", cadastrarCliente);
    formPedido.addEventListener("submit", cadastrarPedido);
});


function cadastrarCliente(event) {
    event.preventDefault();

    const nome = document.getElementById("name").value;
    const email = document.getElementById("email").value;
    

    const cliente = {
        nome: nome,
        email: email
        
    };

    fetch("http://localhost:8080/clientes", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(cliente)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Erro ao cadastrar cliente");
        }
        return response.json();
    })
    .then(() => {
        alert("Cliente cadastrado com sucesso!");
        document.getElementById("formCliente").reset();
    })
    .catch(error => console.error(error));
}


function cadastrarPedido(event) {
    event.preventDefault();

    const descricao = document.getElementById("descricao").value;
    const valorTotal = parseFloat(document.getElementById("valorTotal").value);
    const dataPedido = document.getElementById("dataPedido").value;
    const clienteId = parseInt(document.getElementById("clienteId").value);

    const pedido = {
        descricao: descricao,
        valorTotal: valorTotal,
        dataPedido: dataPedido,
        clienteId: clienteId
    };

    fetch("http://localhost:8080/pedidos", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(pedido)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Erro ao cadastrar pedido");
        }
        return response.json();
    })
    .then(() => {
        alert("Pedido cadastrado com sucesso!");
        document.getElementById("formPedido").reset();
    })
    .catch(error => console.error(error));
}


function listarPedidos() {
    fetch("http://localhost:8080/pedidos")
        .then(response => response.json())
        .then(data => {
            const lista = document.getElementById("listaPedidos");
            lista.innerHTML = "";

            data.forEach(pedido => {
                lista.innerHTML += `   
                    <li>
                        ID: ${pedido.id} |
                        ${pedido.descricao} |
                        R$ ${pedido.valorTotal}
                    </li>
                `;
            });
        })
        .catch(error => console.error(error));
}


function buscarCliente() {
    const nome = document.getElementById("nomeBusca").value;

    if (nome === "") {
        alert("Digite um nome");
        return;
    }

    fetch(`http://localhost:8080/clientes/buscar?nome=${nome}`)
        .then(response => {
            if (!response.ok) {
                throw new Error("Cliente não encontrado");
            }
            return response.json();
        })
        .then(data => {
            const resultado = document.getElementById("resultadoCliente");

            resultado.innerHTML = data.map(cliente => `
                <p>ID: ${cliente.id} - ${cliente.nome} (${cliente.email})</p>
            `).join("");
        })
        .catch(error => {
            console.error(error);
            document.getElementById("resultadoCliente").innerHTML = "Cliente não encontrado";
        });
}