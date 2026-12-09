# 🔐 Infinite Sprint

O Sistema de Login é o módulo de entrada do nosso ecossistema, desenvolvido na disciplina de Programação Orientada a Objetos (POO) pela equipe Lepus Studio. Ele controla o acesso ao sistema e leva a pessoa até os módulos disponíveis: a Agenda de Contatos e o Jogo (Infinite Sprint).

Na arquitetura do código, todas as telas herdam de uma classe base (`TelaBase`), o acesso ao banco fica isolado em classes `DAO` e os módulos se conectam ao menu por um ponto único de integração (`ModuloAgenda`).

## ⚙️ Funcionamento

```text
Tela de Login ──► Menu Principal ──► Jogo ──► Personalização ──► Menu ──► Iniciar Jogo / Opções
                       │
                       └──► Agenda de Contatos
```

* **Tela de Login:** a pessoa informa nome e senha.
  * **Nome ainda não cadastrado:** a conta é criada automaticamente.
  * **Nome já cadastrado:** a senha é conferida; se estiver errada, aparece `"Senha incorreta!"`.
* **Menu Principal:** opções Agenda de Contatos e Jogo.
* **Jogo:** abre a seleção de personagem (4 personagens) e depois o Menu do jogo (Iniciar Jogo e Opções).
* **Opções:** liga/desliga o som (a escolha fica salva) e tem o botão de voltar ao Menu.
* Não há botão de voltar nas outras telas. O diagrama completo está em `docs/diagrams/fluxo-navegacao.png`.

## 🔑 Sobre Nomes e Senhas

* O nome é único em cada computador (maiúsculas e minúsculas contam como o mesmo nome).
* A senha é guardada como hash com salt (SHA-256), nunca em texto puro.
* Não há recuperação de senha: quem esquecer deve criar outro usuário.
* Cada computador tem o seu próprio banco, então os dados de um PC não aparecem em outro.

## 🛠️ Tecnologias

| Item | Uso |
| :--- | :--- |
| ☕ Java 17+ | Linguagem |
| 🎮 libGDX 1.13.1 (LWJGL3) | Janela, telas, fontes e sons |
| 🗄️ SQLite (`sqlite-jdbc`) | Banco local de cada jogador |
| 📦 Maven (`pom.xml`) | Dependências e build |
| 💻 Eclipse | IDE usada pela equipe |

## 📁 Estrutura do Projeto

```text
01-sistema-login/
├── .settings/
│   ├── README.md
│   ├── org.eclipse.core.resources.prefs
│   ├── org.eclipse.jdt.core.prefs
│   └── org.eclipse.m2e.core.prefs
│
├── assets/
│   ├── README.md
│   ├── fonte.fnt
│   ├── fonte.png
│   ├── fundo.png
│   ├── fundo_borrado.png
│   ├── musica.wav
│   ├── personagem1.png
│   ├── personagem2.png
│   ├── personagem3.png
│   └── personagem4.png
│
├── database/
│   ├── DER/
│   ├── DL/
│   ├── scripts/
│   └── README.md
│
├── docs/
│   ├── diagrams/
│   ├── presentation/
│   ├── presentations/
│   ├── ui-ux/
│   │   ├── mockups/
│   │   │   └── README.md
│   │   ├── prototypes/
│   │   │   └── README.md
│   │   └── wireframes/
│   │       └── README.md
│   ├── uml/
│   └── README.md
│
├── resources/
│   ├── icons/
│   ├── imagens/
│   └── README.md
│
├── src/
│   ├── br/edu/ifce/infinitesprint/
│   └── README.md
│
├── support/
│   ├── documents/
│   ├── references/
│   ├── tutorials/
│   ├── videos/
│   └── README.md
│
├── target/
│   └── classes/
│
├── .classpath
├── .gitignore
├── .project
├── README.md
├── build.gradle
└── pom.xml
