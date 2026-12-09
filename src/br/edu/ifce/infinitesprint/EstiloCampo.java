package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Disposable;

/** Visual dos campos de texto (caixa branca com borda escura), usado nas telas de login e de nome. */
final class EstiloCampo implements Disposable {

    static final int LARGURA = 260, ALTURA = 38;

    private final Texture caixa, cursor, selecao;
    private final TextField.TextFieldStyle estilo;

    EstiloCampo(Jogo jogo) {
        caixa = caixaDeTexto();
        cursor = cor(2, 20, Jogo.COR_CONTORNO);
        selecao = cor(1, 1, Jogo.rgba(0, 168, 150, 110));

        TextureRegionDrawable fundo = new TextureRegionDrawable(new TextureRegion(caixa));
        fundo.setLeftWidth(11);
        fundo.setRightWidth(11);
        estilo = new TextField.TextFieldStyle(jogo.fonte, Jogo.rgb(50, 30, 30),
                new TextureRegionDrawable(new TextureRegion(cursor)),
                new TextureRegionDrawable(new TextureRegion(selecao)), fundo);
    }

    /** Cria um campo; topo e medido a partir do topo da tela. */
    TextField novo(int x, int topo, int maxCaracteres) {
        TextField campo = new TextField("", estilo);
        campo.setMaxLength(maxCaracteres);
        campo.setBounds(x, Pintor.y(topo, ALTURA), LARGURA, ALTURA);
        return campo;
    }

    private static Texture cor(int w, int h, Color c) {
        Pixmap p = new Pixmap(w, h, Pixmap.Format.RGBA8888);
        p.setColor(c);
        p.fill();
        Texture t = new Texture(p);
        p.dispose();
        return t;
    }

    private static Texture caixaDeTexto() {
        Pixmap p = new Pixmap(LARGURA, ALTURA, Pixmap.Format.RGBA8888);
        p.setBlending(Pixmap.Blending.None);
        p.setColor(Jogo.COR_BORDA_ESCURA);
        p.fill();
        p.setColor(Jogo.rgba(255, 255, 255, 225));
        p.fillRectangle(3, 3, LARGURA - 6, ALTURA - 6);
        Texture t = new Texture(p);
        p.dispose();
        return t;
    }

    @Override
    public void dispose() {
        caixa.dispose();
        cursor.dispose();
        selecao.dispose();
    }
}