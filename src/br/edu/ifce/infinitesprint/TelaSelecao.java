package br.edu.ifce.infinitesprint;

/** Menu principal do sistema, aberto depois do login: Agenda de Contatos ou Jogo. */
class TelaSelecao extends TelaBase {

    TelaSelecao(Jogo jogo) {
        super(jogo);
        vidro(150, 140, 340, 150);

        stage.addActor(new RotuloPixel(jogo, "MENU PRINCIPAL", 5, Jogo.COR_OURO, 0, 40, Jogo.LARGURA));
        stage.addActor(new BotaoPixel(jogo, "AGENDA DE CONTATOS", Jogo.COR_TURQUESA, 170, 158, 300, 52,
                this::abrirAgenda));
        stage.addActor(new BotaoPixel(jogo, "JOGO", Jogo.COR_TURQUESA, 170, 226, 300, 52,
                () -> jogo.setScreen(jogo.telaPersonalizacao)));
    }

    /** Abre a Agenda quando ela estiver integrada (ver ModuloAgenda); antes disso, mostra um aviso. */
    private void abrirAgenda() {
        if (ModuloAgenda.disponivel()) {
            ModuloAgenda.abrir();
        } else {
            Aviso.mostrar(jogo, stage, "AGENDA DE CONTATOS",
                    "Em breve!\nEste módulo será integrado posteriormente.");
        }
    }
}