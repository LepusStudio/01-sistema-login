package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;

/** Botao estilo pixel art, com chanfro, brilho e efeito de clique. */
class BotaoPixel extends Actor {

    private final Pintor pintor;
    private final int x, topo, w, h;
    private final Clicavel clique;
    private String rotulo;
    private Color base;

    BotaoPixel(Jogo jogo, String rotulo, Color base, int x, int topo, int w, int h, Runnable acao) {
        this.pintor = jogo.pintor;
        this.rotulo = rotulo;
        this.base = base;
        this.x = x;
        this.topo = topo;
        this.w = w;
        this.h = h;
        setBounds(x, Pintor.y(topo, h), w, h);
        clique = new Clicavel(acao);
        addListener(clique);
    }

    void setRotulo(String r) { this.rotulo = r; }
    void setBase(Color c) { this.base = c; }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        boolean press = clique.isVisualPressed();
        int dy = press ? 3 : 0;
        Color c = clique.isOver() ? PixelFonte.clarear(base, 0.18f) : base;

        pintor.ret(batch, Jogo.COR_BORDA_ESCURA, x + 3, topo, w - 6, h);          // contorno com cantos cortados
        pintor.ret(batch, Jogo.COR_BORDA_ESCURA, x, topo + 3, w, h - 6);
        pintor.ret(batch, PixelFonte.escurecer(c, 0.35f), x + 3, topo + 3, w - 6, h - 6); // base/sombra
        pintor.ret(batch, c, x + 3, topo + 3 + dy, w - 6, h - 9 - dy);            // face
        pintor.ret(batch, PixelFonte.clarear(c, 0.45f), x + 3, topo + 3 + dy, w - 6, 3);  // brilho

        int esc = 2;
        int areaTopo = 3 + dy, areaAlt = h - 9 - dy;
        int yLetra = areaTopo + (areaAlt - 7 * esc) / 2;
        PixelFonte.desenharCentrado(pintor, batch, rotulo, x + w / 2, topo + yLetra - PixelFonte.TOPO * esc,
                esc, Jogo.COR_CREME, Jogo.COR_CONTORNO);
    }
}
