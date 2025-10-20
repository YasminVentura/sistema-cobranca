# Sistema de Cobrança (Agiota Moderno)

## Descrição

Este projeto implementa um sistema simples de gestão de dívidas utilizando o framework Spring Boot e tem como foco a aplicação do **Padrão de Projeto Observer** em Java.

### Contexto

O sistema simula um **"agiota moderno"** que utiliza a tecnologia para automatizar suas cobranças. O devedor é notificado automaticamente via e-mail se a data de vencimento for igual a data atual do sistema.

O projeto foi desenvolvido como requisito de nota para a disciplina de Programação 3 (que aborda Programação Orientada a Objetos com Java), com o intuito de demonstrar o funcionamento e a utilidade do **Observer Pattern**.

### Tecnologias utilizadas

**Principais:**

- Java 21
- Spring Boot 3.5
- MapStruct
- Spring Mail
- HTML, CSS e JavaScript (para a interface web simples)
- Docker & Docker Compose

### Padrão de Projeto: Observer

O padrão _Observer_ é implementado para garantir que o envio de e-mail seja uma ação separada da manipulação dos dados do devedor:

- **Subject (Observável):** O `DevedorServico` é o responsável por manter a lista de `ObservadorDevedor` e notifica todos eles após registrar um novo devedor ou atualizar a data de vencimento.
- **Observer (Observador):** O `ObservadorEmail` escuta as notificações e, ao ser acionado, verifica se a data de vencimento da dívida é igual à data atual do servidor para então disparar o e-mail de cobrança via `EmailService`.

## Como executar

1.  Clone o repositório:

```bash
   git clone https://github.com/YasminVentura/sistema-cobranca.git
   cd sistema-cobranca
```

2.  Execute a aplicação e o servidor de e-mails (MailHog) com Docker Compose:

```bash
   docker-compose up --build
```

A aplicação Spring Boot estará disponível em `http://localhost:8080`.

### Visualização e Teste

Após a inicialização do Docker Compose, você pode acessar:

- **Interface Web:** `http://localhost:8080/`

  - Acesse o front-end simples para visualizar, cadastrar e atualizar as dívidas diretamente pelo navegador.

- **Caixa de Entrada de E-mails (MailHog):** `http://localhost:8025/`

  - Acompanhe os e-mails de cobrança enviados pelo sistema. O e-mail é disparado automaticamente se a data de vencimento for a data atual do sistema.

- **API (Endpoints):**
  - Os endpoints REST estão disponíveis em `http://localhost:8080/devedores`.
  - Você pode importar a collection do Postman (`sistema-cobranca.postman_collection.json`), localizada na raiz do projeto, para testar as requisições `POST` (registrar), `GET` (buscar todos) e `PATCH` (atualizar data de vencimento).
