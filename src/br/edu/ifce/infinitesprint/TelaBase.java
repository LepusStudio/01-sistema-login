package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** Tela com o fundo animado (video) e caixas de "vidro" desfocado/translucido. */
abstract class TelaBase extends ScreenAdapter {

    // Organizacao das folhas de quadros (fundo.png e fundo_borrado.png)
    private static final int QUADROS = 53, COLUNAS = 8;
    private static final int LARG_QUADRO = 240, ALT_QUADRO = 144;
    private static final int LARG_BORRADO = 80, ALT_BORRADO = 50;

    protected final Jogo jogo;
    protected final Stage stage;
    /** Retangulos com y medido a partir do topo. */
    private final Array<Rectangle> vidros = new Array<>();
    private final TextureRegion quadro, borrado;
    private final Texture degrade;

    TelaBase(Jogo jogo) {
        this.jogo = jogo;
        this.stage = new Stage(new FitViewport(Jogo.LARGURA, Jogo.ALTURA), jogo.batch);
        this.quadro = new TextureRegion(jogo.fundo);
        this.borrado = new TextureRegion(jogo.fundoBorrado);

        // leve escurecida para destacar a interface
        Pixmap p = new Pixmap(1, 256, Pixmap.Format.RGBA8888);
        p.setBlending(Pixmap.Blending.None);
        for (int i = 0; i < 256; i++) {
            p.setColor(10 / 255f, 5 / 255f, 20 / 255f, (70 + 80 * i / 255f) / 255f);
            p.drawPixel(0, i);
        }
        degrade = new Texture(p);
        p.dispose();
    }

    protected void vidro(int x, int y, int w, int h) {
        vidros.add(new Rectangle(x, y, w, h));
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);
        Gdx.graphics.setSystemCursor(Cursor.SystemCursor.Arrow);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        stage.getViewport().apply();
        SpriteBatch batch = jogo.batch;
        batch.setProjectionMatrix(stage.getCamera().combined);
        batch.begin();
        desenharFundo(batch);
        batch.end();
        stage.act(delta);
        stage.draw();
    }

    private void desenharFundo(SpriteBatch batch) {
        int i = (int) ((TimeUtils.millis() / 100) % QUADROS);
        int col = i % COLUNAS, lin = i / COLUNAS;

        // cobre a tela toda mantendo a proporcao
        float s = Math.max((float) Jogo.LARGURA / LARG_QUADRO, (float) Jogo.ALTURA / ALT_QUADRO);
        float w = LARG_QUADRO * s, h = ALT_QUADRO * s;
        quadro.setRegion(col * (LARG_QUADRO + 2) + 1, lin * (ALT_QUADRO + 2) + 1, LARG_QUADRO, ALT_QUADRO);
        batch.draw(quadro, (Jogo.LARGURA - w) / 2, (Jogo.ALTURA - h) / 2, w, h);

        // desfoque: mesmo trecho, tirado da versao reduzida 8x
        float tw = jogo.fundoBorrado.getWidth(), th = jogo.fundoBorrado.getHeight();
        float x0 = col * (LARG_BORRADO + 2) + 1, y0 = lin * (ALT_BORRADO + 2) + 1;
        for (Rectangle r : vidros) {
            borrado.setRegion((x0 + r.x / 8) / tw, (y0 + r.y / 8) / th,
                    (x0 + (r.x + r.width) / 8) / tw, (y0 + (r.y + r.height) / 8) / th);
            batch.draw(borrado, r.x, Pintor.y(r.y, r.height), r.width, r.height);
        }

        batch.draw(degrade, 0, 0, Jogo.LARGURA, Jogo.ALTURA);

        Pintor p = jogo.pintor;
        Color escuro = Jogo.rgba(22, 12, 34, 125);
        Color reflexo = Jogo.rgba(255, 255, 255, 22);
        Color borda = Jogo.rgba(255, 255, 255, 170);
        Color contorno = Jogo.rgba(0, 0, 0, 90);
        for (Rectangle r : vidros) {
            p.ret(batch, escuro, r.x, r.y, r.width, r.height);
            p.ret(batch, reflexo, r.x, r.y, r.width, r.height / 3);
            p.moldura(batch, borda, r.x, r.y, r.width, r.height, 2);
            p.moldura(batch, contorno, r.x - 1, r.y - 1, r.width + 2, r.height + 2, 1);
        }
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
        degrade.dispose();
    }
}
