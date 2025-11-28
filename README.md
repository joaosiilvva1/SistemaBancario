# 🏦 Sistema Bancário  

Sistema Bancário — projeto acadêmico desenvolvido para a FECAF.  

---

## 📖 Sobre o Projeto  
O Sistema Bancário é uma aplicação web que simula operações básicas de um banco: cadastro de usuários, autenticação, consulta de saldo, movimentações (depósito, saque, transferência), histórico de transações e interface de gerenciamento de contas.  
O objetivo é demonstrar fundamentos de backend, frontend, persistência de dados e boas práticas de código e arquitetura web em um contexto realista.  

---

## ⭐ Funcionalidades Principais  

- 🔐 **Cadastro de usuários** (nome, email, senha)  
- 🔑 **Login e autenticação de usuários**  
- 💵 **Consulta de saldo disponível**  
- 💳 **Operações bancárias**: depósito, saque e transferência entre contas  
- 📄 **Histórico de transações** com data, tipo (depósito/saque/transferência), valores e detalhes  
- 🧾 **Interface amigável e responsiva** — acesso via desktop ou mobile  
- 📂 **Área de contas e transações segregadas por usuário** — cada usuário só vê seus próprios dados  

---

## 📂 Estrutura Geral do Projeto  

SistemaBancario/
├── frontend/ # (caso tenha interface web)
│ ├── index.html / pages
│ ├── styles/ # CSS ou stylesheets
│ └── scripts/ # JS ou lógica de frontend
├── backend/ # (caso haja backend, API ou servidor)
│ ├── routes/
│ ├── controllers/ # lógica de contas, transações, usuários
│ ├── models/ # definição de dados / banco
│ └── server.js (ou equivalente)
├── database/ # (se usar arquivos ou migrations/seeders)
│ └── ... # rota para dados iniciais ou scripts de setup
├── README.md # Este arquivo
└── .gitignore # Itens para ignorar no Git

yaml
Copiar código

*(Caso sua estrutura seja diferente, mantenha apenas o que existir.)*  

---

## 🧰 Tecnologias Utilizadas  

- **HTML5, CSS3, JavaScript** — Interface Web (se frontend estiver implementado)  
- **Backend**: (coloque aqui a linguagem / framework que você usou — ex: Node.js + Express / Python / Java / PHP / etc)  
- **Banco de dados**: (ex: SQLite, PostgreSQL, MySQL — conforme o usado)  
- **Versão de controle**: Git / GitHub  
- Outras bibliotecas ou ferramentas utilizadas (se houver)  

---

## 🚀 Como Rodar o Projeto Localmente  

1. Clone o repositório:  
   ```bash
   git clone https://github.com/joaosiilvva1/SistemaBancario.git
Acesse a pasta do projeto:

bash
Copiar código
cd SistemaBancario
Se houver backend: instale dependências (exemplo em Node.js):

bash
Copiar código
npm install
Em seguida rode o servidor:

bash
Copiar código
npm start
Abra o frontend no navegador (se aplicável) ou acesse a rota indicada pelo backend.

⚠️ Se o projeto for estático (sem backend), basta abrir o index.html no navegador.

📄 Exemplo de Uso
Ação	Resultado esperado
Login com usuário	Acesso à área restrita com saldo e histórico
Depósito / Saque	Saldo atualizado; transação registrada no histórico
Transferência	Valor debitado da origem e creditado no destino
Consulta de saldo	Visualização do saldo atual
Ver histórico	Lista de transações com datas e tipos detalhados

👥 Autores / Colaboradores
João Vítor da Silva Batista — desenvolvedor principal / autor do projeto

📄 Licença
Este projeto foi desenvolvido exclusivamente para fins educacionais.
Qualquer utilização ou modificação do código deve manter os créditos e referências ao autor original.

