package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.TimeUtils;

/** Cartao de selecao de personagem. */
class CartaoPersonagem extends Actor {

    private final Pintor pintor;
    private final Texture sprite;
    private final int x, topo, w, h;
    private boolean selecionado;

    CartaoPersonagem(Jogo jogo, Texture sprite, int x, int topo, int w, int h, Runnable acao) {
        this.pintor = jogo.pintor;
        this.sprite = sprite;
        this.x = x;
        this.topo = topo;
        this.w = w;
        this.h = h;
        setBounds(x, Pintor.y(topo, h), w, h);
        addListener(new Clicavel(acao));
    }

    void setSelecionado(boolean s) { this.selecionado = s; }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        if (selecionado) {
            pintor.ret(batch, Jogo.rgba(255, 205, 60, 55), x, topo, w, h);
            pintor.moldura(batch, Jogo.COR_OURO, x, topo, w, h, 5);
            pintor.moldura(batch, Jogo.COR_CONTORNO, x - 2, topo - 2, w + 4, h + 4, 2);
        }

        // sombra no chao
        pintor.elipse(batch, new Color(0, 0, 0, (selecionado ? 70 : 50) / 255f), x + w / 2 - 38, topo + 170, 76, 12);

        int balanco = selecionado ? (int) Math.round(4 * Math.sin(TimeUtils.millis() / 180.0)) : 0;
        int sx = x + (w - sprite.getWidth()) / 2;
        int sy = topo + 18 + (150 - sprite.getHeight()) + (selecionado ? -4 : 0) + balanco;
        batch.draw(sprite, sx, Pintor.y(sy, sprite.getHeight()));
    }
}