package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.utils.Disposable;

final class Pintor implements Disposable {

    private final Texture ponto, circulo;

    Pintor() {
        Pixmap p = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        p.setColor(Color.WHITE);
        p.fill();
        ponto = new Texture(p);
        p.dispose();

        Pixmap c = new Pixmap(64, 64, Pixmap.Format.RGBA8888);
        c.setColor(Color.WHITE);
        c.fillCircle(32, 32, 31);
        circulo = new Texture(c);
        circulo.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        c.dispose();
    }

    /** Converte o y do topo para o y do libGDX. */
    static float y(float topo, float altura) {
        return Jogo.ALTURA - topo - altura;
    }

    void ret(Batch b, Color cor, float x, float topo, float w, float h) {
        b.setColor(cor);
        b.draw(ponto, x, y(topo, h), w, h);
        b.setColor(Color.WHITE);
    }

    /** Moldura com a espessura desenhada para dentro do retangulo. */
    void moldura(Batch b, Color cor, float x, float topo, float w, float h, float e) {
        ret(b, cor, x, topo, w, e);
        ret(b, cor, x, topo + h - e, w, e);
        ret(b, cor, x, topo + e, e, h - 2 * e);
        ret(b, cor, x + w - e, topo + e, e, h - 2 * e);
    }

    void elipse(Batch b, Color cor, float x, float topo, float w, float h) {
        b.setColor(cor);
        b.draw(circulo, x, y(topo, h), w, h);
        b.setColor(Color.WHITE);
    }

    @Override
    public void dispose() {
        ponto.dispose();
        circulo.dispose();
    }
}