// Cole este código em: src/main/resources/static/script.js

// Executa a função buscarDevedores() assim que a página termina de carregar
window.onload = function() {
    buscarDevedores();
};

/**
 * Busca a lista de devedores no backend e atualiza a tabela no HTML.
 */
async function buscarDevedores() {
    try {
        const response = await fetch('/devedores/todos');

        if (!response.ok) {
            throw new Error(`Erro HTTP! status: ${response.status}`);
        }

        const devedores = await response.json();
        const tabelaBody = document.querySelector("#tabela-devedores tbody");
        tabelaBody.innerHTML = '';

        // Vamos verificar os dados que chegam do backend
        console.log("Dados recebidos do backend:", devedores);

        devedores.forEach(devedor => {
            const tr = document.createElement('tr');

            // ***** PONTO DE VERIFICAÇÃO IMPORTANTE *****
            // Isso irá mostrar no console do navegador o que a função de formatar está recebendo.
            console.log("Formatando data para o devedor:", devedor.nome, "| Valor recebido:", devedor.dataVencimento);

           // Dentro da função buscarDevedores, no forEach...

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
        console.error('Falha ao buscar devedores:', error);
        alert('Não foi possível carregar a lista de devedores.');
    }
}

// Substitua o seu addEventListener antigo por este
document.getElementById('form-cadastro').addEventListener('submit', async function(event) {
    // Impede o comportamento padrão do formulário, que é recarregar a página
    event.preventDefault();

    // --- INÍCIO DA NOVA VERIFICAÇÃO DE DATA ---

    // 1. Pega a data selecionada pelo usuário no formulário
    const dataSelecionadaString = document.getElementById('dataVencimento').value;

    // 2. Pega a data de hoje. Precisamos zerar as horas para comparar apenas os dias.
    const hoje = new Date();
    hoje.setHours(0, 0, 0, 0); // Zera horas, minutos, segundos e milissegundos

    // 3. Converte a data selecionada (que é uma string "AAAA-MM-DD") para um objeto Date.
    // O construtor new Date("AAAA-MM-DD") pode ter problemas com fuso horário.
    // A forma mais segura é quebrar a string e criar a data em UTC para evitar erros.
    const partesData = dataSelecionadaString.split('-').map(Number);
    const dataSelecionada = new Date(Date.UTC(partesData[0], partesData[1] - 1, partesData[2]));

    /*
    // 4. Compara se a data selecionada é anterior a hoje
    if (dataSelecionada < hoje) {
        // Se for, mostra o alerta de erro e para a execução da função aqui.
        alert('Erro: A data de vencimento não pode ser uma data anterior ao dia atual. Por favor, selecione uma data válida.');
        return; // Impede que o resto do código seja executado
    }
*/
    // --- FIM DA NOVA VERIFICAÇÃO DE DATA ---

    // Se a data for válida, o código continua normalmente...
    const dadosDevedor = {
        nome: document.getElementById('nome').value,
        email: document.getElementById('email').value,
        valorDivida: parseFloat(document.getElementById('valorDivida').value),
        dataVencimento: dataSelecionadaString // Enviamos a string original para o backend
    };

    try {
        // Envia os dados para o endpoint de cadastro no backend via POST
        const response = await fetch('/devedores', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(dadosDevedor)
        });

        if (response.ok) {
            alert('Devedor cadastrado com sucesso!');
            this.reset();          // Limpa os campos do formulário
            buscarDevedores();     // Atualiza a tabela com o novo devedor
        } else {
            // Se o backend retornar um erro, mostra uma mensagem
            const erro = await response.text();
            alert(`Erro ao cadastrar devedor: ${erro}`);
        }
    } catch (error) {
        console.error('Erro na requisição de cadastro:', error);
        alert('Ocorreu um erro de comunicação ao tentar cadastrar.');
    }
});


/**
 * Função inteligente para formatar a data que vem do backend Java.
 * Ela consegue lidar com o formato de string "AAAA-MM-DD" e o formato de array [AAAA, MM, DD].
 * @param {string | Array<number>} dataInput - A data no formato string ou array.
 * @returns {string} A data formatada como DD/MM/AAAA.
 */
function formatarData(dataInput) {
    // Caso 1: A data é uma string, como "2025-10-25" (O SEU CASO!)
    if (typeof dataInput === 'string') {
        const parts = dataInput.split('-'); // Divide a string em ["2025", "10", "25"]
        if (parts.length < 3) {
            return 'Data inválida (string)';
        }
        const [ano, mes, dia] = parts;
        return `${dia}/${mes}/${ano}`; // Retorna "25/10/2025"
    }

    // Caso 2: A data é um array, como [2025, 10, 25]
    if (Array.isArray(dataInput) && dataInput.length >= 3) {
        const [ano, mes, dia] = dataInput;
        const diaFormatado = String(dia).padStart(2, '0');
        const mesFormatado = String(mes).padStart(2, '0');
        return `${diaFormatado}/${mesFormatado}/${ano}`;
    }

    // Se não for nenhum dos formatos esperados, retorna o erro.
    return 'Formato de data desconhecido';
}
// Adicione este código ao FINAL do seu arquivo script.js

// Usamos "escuta de eventos" na tabela inteira para capturar cliques nos botões
// que são adicionados dinamicamente. Isso se chama Event Delegation.
document.getElementById('tabela-devedores').addEventListener('click', function(event) {
    // Verifica se o elemento clicado foi um botão com a classe 'btn-atualizar'
    if (event.target && event.target.classList.contains('btn-atualizar')) {
        const botao = event.target;

        // 1. Pega o nome do devedor que guardamos no atributo 'data-nome'
        const nomeDevedor = botao.dataset.nome;

        // 2. Encontra o campo de data correspondente, que é o elemento irmão anterior do botão
        const inputData = botao.previousElementSibling;
        const novaData = inputData.value;

        // 3. Validação: Verifica se o usuário selecionou uma data
        if (!novaData) {
            alert('Por favor, selecione uma nova data para atualizar.');
            return;
        }

        // 4. (Opcional, mas recomendado) Reutiliza a validação de data passada
        const hoje = new Date();
        hoje.setHours(0, 0, 0, 0);
        const partesData = novaData.split('-').map(Number);
        const dataSelecionada = new Date(Date.UTC(partesData[0], partesData[1] - 1, partesData[2]));
/*
        if (dataSelecionada < hoje) {
            alert('Erro: A nova data de vencimento não pode ser uma data passada.');
            return;
        }
*/
        // 5. Chama a função que realmente faz a chamada para a API
        atualizarDataVencimento(nomeDevedor, dataSelecionada);
    }
});


/**
 * Envia a requisição PATCH para o backend para atualizar a data de vencimento.
 * @param {string} nome - O nome do devedor a ser atualizado.
 * @param {string} data - A nova data no formato "AAAA-MM-DD".
 */
async function atualizarDataVencimento(nome, data) {
    try {
        // Usamos encodeURIComponent para garantir que nomes com espaços (ex: "Bruno Silva") funcionem no URL
        const response = await fetch(`/devedores/${encodeURIComponent(nome)}`, {
            method: 'PATCH',
            headers: {
                'Content-Type': 'application/json'
            },
            // O corpo da requisição precisa ser um JSON no formato que o backend espera
            body: JSON.stringify({ dataVencimento: data })
        });

        if (response.ok) {
            alert('Data de vencimento atualizada com sucesso!');
            buscarDevedores(); // Recarrega a lista para mostrar a data atualizada
        } else {
            const erro = await response.text();
            alert(`Erro ao atualizar data: ${erro}`);
        }
    } catch (error) {
        console.error('Erro na requisição de atualização:', error);
        alert('Ocorreu um erro de comunicação ao tentar atualizar a data.');
    }
}