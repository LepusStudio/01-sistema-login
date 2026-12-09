package br.edu.ifce.infinitesprint;

class TelaPersonalizacao extends TelaBase {

    private final CartaoPersonagem[] cartoes = new CartaoPersonagem[Jogo.QTD_PERSONAGENS];

    TelaPersonalizacao(Jogo jogo) {
        super(jogo);
        stage.addActor(new RotuloPixel(jogo, "SELECIONE SEU PERSONAGEM", 3, Jogo.COR_OURO, 0, 22, Jogo.LARGURA));

        final int cw = 135, ch = 200, y = 95, espaco = 14;
        final int x0 = (Jogo.LARGURA - (cartoes.length * cw + (cartoes.length - 1) * espaco)) / 2;

        for (int i = 0; i < cartoes.length; i++) {
            final int idx = i;
            final int x = x0 + i * (cw + espaco);
            vidro(x, y, cw, ch);
            cartoes[i] = new CartaoPersonagem(jogo, jogo.personagens[i], x, y, cw, ch, () -> selecionar(idx));
            stage.addActor(cartoes[i]);
        }
        selecionar(0);

        stage.addActor(new BotaoPixel(jogo, "CONTINUAR", Jogo.COR_TURQUESA, 235, 322, 170, 44,
                () -> {
                    jogo.salvarAvatar();
                    jogo.setScreen(jogo.telaMenu);
                }));
    }

    private void selecionar(int idx) {
        jogo.avatarEscolhido = String.valueOf(idx + 1);
        for (int j = 0; j < cartoes.length; j++) {
            if (cartoes[j] != null) cartoes[j].setSelecionado(j == idx);
        }
    }

    /** Marca o personagem que estava salvo. */
    @Override
    public void show() {
        super.show();
        int idx = 0;
        try {
            idx = Integer.parseInt(jogo.avatarEscolhido) - 1;
        } catch (NumberFormatException e) {
            idx = 0;
        }
        if (idx < 0 || idx >= cartoes.length) idx = 0;
        selecionar(idx);
    }
}