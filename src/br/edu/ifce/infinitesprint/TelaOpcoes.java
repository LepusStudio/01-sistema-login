package br.edu.ifce.infinitesprint;

class TelaOpcoes extends TelaBase {

    private final BotaoPixel btnSom;

    TelaOpcoes(Jogo jogo) {
        super(jogo);
        vidro(170, 140, 300, 160);

        stage.addActor(new RotuloPixel(jogo, "OPÇÕES", 6, Jogo.COR_OURO, 0, 34, Jogo.LARGURA));

        btnSom = new BotaoPixel(jogo, "", Jogo.COR_TURQUESA, 190, 158, 260, 52, () -> {
            jogo.alternarSom();
            atualizarSom();
        });
        atualizarSom();
        stage.addActor(btnSom);

        stage.addActor(new BotaoPixel(jogo, "VOLTAR AO MENU", Jogo.COR_AZUL, 190, 228, 260, 52,
                () -> jogo.setScreen(jogo.telaMenu)));
    }

    @Override
    public void show() {
        super.show();
        atualizarSom();
    }

    private void atualizarSom() {
        btnSom.setRotulo(jogo.somAtivo ? "SOM: LIGADO" : "SOM: DESLIGADO");
        btnSom.setBase(jogo.somAtivo ? Jogo.COR_TURQUESA : Jogo.COR_CINZA);
    }
}