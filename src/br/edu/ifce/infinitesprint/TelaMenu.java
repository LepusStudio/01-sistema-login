package br.edu.ifce.infinitesprint;

class TelaMenu extends TelaBase {

    TelaMenu(Jogo jogo) {
        super(jogo);
        vidro(180, 140, 280, 150);

        stage.addActor(new RotuloPixel(jogo, "MENU", 6, Jogo.COR_OURO, 0, 34, Jogo.LARGURA));
        stage.addActor(new BotaoPixel(jogo, "INICIAR JOGO", Jogo.COR_TURQUESA, 200, 156, 240, 52, this::iniciarJogo));
        stage.addActor(new BotaoPixel(jogo, "OPÇÕES", Jogo.COR_AZUL, 200, 224, 240, 52,
                () -> jogo.setScreen(jogo.telaOpcoes)));
    }

    /** Troque este aviso por jogo.setScreen(...) quando a tela da corrida existir. */
    private void iniciarJogo() {
        Aviso.mostrar(jogo, stage, "INFINITE SPRINT",
                "O jogo já vai começar!\nJogador: " + jogo.nomeJogador + "\nPersonagem: " + jogo.avatarEscolhido);
    }
}