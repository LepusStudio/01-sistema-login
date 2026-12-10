# 💻 Código-Fonte (`src/`)

## 📌 Objetivo

Esta pasta reúne as classes Java responsáveis pela lógica do jogo, interfaces gráficas (**libGDX**), persistência de dados (**SQLite / DAO**) e integração do módulo de login e agenda do projeto **Infinite Sprint** (`01-sistema-login`), desenvolvido na disciplina de **Programação Orientada a Objetos (POO)** pela equipe **Lepus Studio**.

---

## 📁 Classes do Pacote (`br.edu.ifce.infinitesprint`)

```text
src/
│
├── README.md                      # Documentação da pasta de código-fonte
│
└── br/edu/ifce/infinitesprint/
    ├── DesktopLauncher.java       # Ponto de entrada (main) e configuração da janela desktop (LWJGL3)
    ├── Jogo.java                  # Classe principal do ciclo de vida do jogo e gerenciamento de telas
    │
    ├── TelaBase.java              # Classe base abstrata compartilhada entre as telas do sistema
    ├── TelaLogin.java             # Tela de autenticação e cadastro de usuários
    ├── TelaMenu.java              # Tela do menu principal de navegação
    ├── TelaSelecao.java           # Tela de escolha dos 4 personagens jogáveis
    ├── TelaPersonalizacao.java    # Tela de personalização visual/atributos do personagem
    ├── TelaOpcoes.java            # Tela de configurações (áudio/música e preferências)
    │
    ├── Aviso.java                 # Componente visual de alertas e mensagens de feedback na tela
    ├── BotaoPixel.java            # Componente customizado de botão no estilo pixel-art
    ├── CartaoPersonagem.java      # Card visual para exibição e seleção de personagens
    ├── Clicavel.java              # Interface para elementos interativos clicáveis
    ├── EstiloCampo.java           # Estilização dos campos de entrada de texto
    ├── PixelFonte.java            # Utilitário de carregamento e renderização da fonte bitmap
    ├── Pintor.java                # Classe auxiliar para desenho de elementos gráficos na tela
    ├── RotuloPixel.java           # Componente de rótulo/texto no estilo pixel-art
    │
    ├── Jogador.java               # Modelo de dados do jogador/usuário
    ├── JogadorDAO.java            # Operações de banco de dados (CRUD/autenticação) para Jogador
    ├── Partida.java               # Modelo de dados das partidas e pontuações
    ├── PartidaDAO.java            # Operações de banco de dados para registro e consulta de partidas
    ├── ConexaoBanco.java          # Gerenciamento da conexão com o banco de dados SQLite
    │
    └── ModuloAgenda.java          # Módulo de integração com a Agenda de Contatos
