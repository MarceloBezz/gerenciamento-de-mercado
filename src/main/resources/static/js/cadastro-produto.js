const campoValor = document.getElementById("preco");
const campoNome = document.getElementById("nome");
const campoDescricao = document.getElementById("descricao");
const btnSalvar = document.getElementById("btn-salvar");
const linkSelected = document.getElementById("link-cadastro-produto")
const historicoContainer = document.getElementById("historico-precos");
const historicoMensagem = document.getElementById("historico-precos-mensagem");
const historicoTabela = document.getElementById("historico-precos-tabela");
const historicoCorpo = document.getElementById("historico-precos-corpo");

campoValor.addEventListener("input", () => {
    campoValor.value = campoValor.value.replace(/,/g, ".");
});

document.addEventListener("DOMContentLoaded", () => {
    if (campoNome.value != "") {
        btnSalvar.textContent = "Alterar Produto"
        campoNome.readOnly = true;
        campoDescricao.readOnly = true;
    } 
    linkSelected.classList.add("active")

    if (historicoContainer) {
        carregarHistoricoPrecos();
    }
})

async function carregarHistoricoPrecos() {
    const produtoId = document.querySelector('input[name="id"]').value;

    try {
        const resposta = await fetch(`/api/produtos/${encodeURIComponent(produtoId)}/historico-precos`, {
            headers: { Accept: "application/json" }
        });

        if (!resposta.ok) {
            throw new Error("Falha ao carregar o histórico");
        }

        const historico = await resposta.json();
        historicoCorpo.replaceChildren(...historico.map(criarLinhaHistorico));
        historicoTabela.hidden = historico.length === 0;
        historicoMensagem.hidden = historico.length > 0;
        historicoMensagem.textContent = "Este produto ainda não tem alterações de preço.";
    } catch {
        historicoTabela.hidden = true;
        historicoMensagem.hidden = false;
        historicoMensagem.textContent = "Não foi possível carregar o histórico de preços.";
    }
}

function criarLinhaHistorico(registro) {
    const linha = document.createElement("tr");
    const data = new Date(registro.dataOperacao);

    [
        new Intl.DateTimeFormat("pt-BR", { dateStyle: "short", timeStyle: "short" }).format(data),
        formatarPreco(registro.valorAntigo),
        formatarPreco(registro.valorNovo)
    ].forEach((valor) => {
        const celula = document.createElement("td");
        celula.textContent = valor;
        linha.appendChild(celula);
    });

    return linha;
}

function formatarPreco(valor) {
    return new Intl.NumberFormat("pt-BR", { style: "currency", currency: "BRL" }).format(valor);
}

setTimeout(() => {
    const alert = document.getElementById("alert-sucesso");
    if (alert) {
        alert.style.opacity = "0";
        setTimeout(() => alert.remove(), 500);
    }
}, 4500);