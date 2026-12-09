package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Align;

/** Janela de aviso dentro do jogo. */
class Aviso extends Group {

    private static final int X = 120, TOPO = 105, W = 400, H = 190;

    private Aviso(final Jogo jogo, final String titulo, final String mensagem) {
        // cobre a tela inteira, bloqueando cliques no que esta atras
        Actor caixa = new Actor() {
            @Override
            public void draw(Batch batch, float parentAlpha) {
                Pintor p = jogo.pintor;
                p.ret(batch, Jogo.rgba(0, 0, 0, 150), 0, 0, Jogo.LARGURA, Jogo.ALTURA);
                p.ret(batch, Jogo.rgba(34, 20, 50, 245), X, TOPO, W, H);
                p.moldura(batch, Jogo.COR_OURO, X, TOPO, W, H, 3);
                PixelFonte.desenharCentrado(p, batch, titulo, Jogo.LARGURA / 2, TOPO + 12, 2,
                        Jogo.COR_OURO, Jogo.COR_CONTORNO);
                jogo.fonte.setColor(Jogo.COR_CREME);
                jogo.fonte.draw(batch, mensagem, X + 20, Jogo.ALTURA - TOPO - 52, W - 40, Align.center, true);
            }
        };
        caixa.setBounds(0, 0, Jogo.LARGURA, Jogo.ALTURA);
        addActor(caixa);
    }

    static void mostrar(Jogo jogo, final Stage stage, String titulo, String mensagem) {
        final Actor focoAnterior = stage.getKeyboardFocus();
        final Aviso aviso = new Aviso(jogo, titulo, mensagem);
        final Runnable fechar = () -> {
            aviso.remove();
            stage.setKeyboardFocus(focoAnterior);
        };
        aviso.addActor(new BotaoPixel(jogo, "OK", Jogo.COR_TURQUESA, 260, TOPO + H - 56, 120, 42, fechar));
        aviso.addListener(new InputListener() {
            @Override
            public boolean keyDown(InputEvent event, int keycode) {
                if (keycode == Input.Keys.ENTER || keycode == Input.Keys.ESCAPE) {
                    fechar.run();
                    return true;
                }
                return false;
            }
        });
        stage.addActor(aviso);
        stage.setKeyboardFocus(aviso);
    }
}
