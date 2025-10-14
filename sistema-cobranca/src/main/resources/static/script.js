window.onload = buscarDevedores;

async function buscarDevedores() {
    try {
        const response = await fetch('/devedores');
        if (!response.ok) throw new Error(`Erro HTTP! status: ${response.status}`);

        const devedores = await response.json();
        const tabelaBody = document.querySelector("#tabela-devedores tbody");
        tabelaBody.innerHTML = '';

        devedores.forEach(devedor => {
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>${devedor.nome}</td>
                <td>${devedor.email}</td>
                <td>${devedor.valorDivida.toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' })}</td>
                <td>${formatarData(devedor.dataVencimento)}</td>
                <td class="acoes">
                    <input type="date" class="input-nova-data">
                    <button class="btn-atualizar" data-nome="${devedor.nome}">Atualizar</button>
                </td>
            `;
            tabelaBody.appendChild(tr);
        });
    } catch (error) {
        alert('Não foi possível carregar a lista de devedores.');
    }
}

document.getElementById('form-cadastro').addEventListener('submit', async function(event) {
    event.preventDefault();

    const dadosDevedor = {
        nome: document.getElementById('nome').value,
        email: document.getElementById('email').value,
        valorDivida: parseFloat(document.getElementById('valorDivida').value),
        dataVencimento: document.getElementById('dataVencimento').value
    };

    try {
        const response = await fetch('/devedores', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(dadosDevedor)
        });

        if (response.ok) {
            alert('Devedor cadastrado com sucesso!');
            this.reset();
            buscarDevedores();
        } else {
            const erro = await response.text();
            alert(`Erro ao cadastrar devedor: ${erro}`);
        }
    } catch {
        alert('Ocorreu um erro de comunicação ao tentar cadastrar.');
    }
});

function formatarData(dataInput) {
    if (typeof dataInput === 'string') {
        const parts = dataInput.split('-');
        if (parts.length < 3) return 'Data inválida';
        const [ano, mes, dia] = parts;
        return `${dia}/${mes}/${ano}`;
    }
    if (Array.isArray(dataInput) && dataInput.length >= 3) {
        const [ano, mes, dia] = dataInput;
        return `${String(dia).padStart(2, '0')}/${String(mes).padStart(2, '0')}/${ano}`;
    }
    return 'Formato de data desconhecido';
}

document.getElementById('tabela-devedores').addEventListener('click', function(event) {
    if (event.target && event.target.classList.contains('btn-atualizar')) {
        const botao = event.target;
        const nomeDevedor = botao.dataset.nome;
        const inputData = botao.previousElementSibling;
        const novaData = inputData.value;

        if (!novaData) {
            alert('Por favor, selecione uma nova data para atualizar.');
            return;
        }

        atualizarDataVencimento(nomeDevedor, novaData);
    }
});

async function atualizarDataVencimento(nome, data) {
    try {
        const response = await fetch(`/devedores/${encodeURIComponent(nome)}`, {
            method: 'PATCH',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ dataVencimento: data })
        });

        if (response.ok) {
            alert('Data de vencimento atualizada com sucesso!');
            buscarDevedores();
        } else {
            const erro = await response.text();
            alert(`Erro ao atualizar data: ${erro}`);
        }
    } catch {
        alert('Ocorreu um erro de comunicação ao tentar atualizar a data.');
    }
}