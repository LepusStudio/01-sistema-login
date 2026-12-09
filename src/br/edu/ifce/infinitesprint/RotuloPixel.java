package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;

/** Titulo/texto na fonte pixel. */
class RotuloPixel extends Actor {

    private final Pintor pintor;
    private final String texto;
    private final int x, topo, largura, esc;
    private final Color preench, borda;
    private final boolean centrado;

    RotuloPixel(Jogo jogo, String texto, int esc, Color preench, int x, int topo, int largura) {
        this(jogo, texto, esc, preench, x, topo, largura, true);
    }

    RotuloPixel(Jogo jogo, String texto, int esc, Color preench, int x, int topo, int largura, boolean centrado) {
        this.pintor = jogo.pintor;
        this.texto = texto;
        this.esc = esc;
        this.preench = preench;
        this.borda = Jogo.COR_CONTORNO;
        this.x = x;
        this.topo = topo;
        this.largura = largura;
        this.centrado = centrado;
        setTouchable(Touchable.disabled);
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        if (centrado) {
            PixelFonte.desenharCentrado(pintor, batch, texto, x + largura / 2, topo, esc, preench, borda);
        } else {
            PixelFonte.desenhar(pintor, batch, texto, x, topo, esc, preench, borda);
        }
    }
}