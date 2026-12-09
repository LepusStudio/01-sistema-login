package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

/** Clique que tambem troca o cursor para "maozinha". */
class Clicavel extends ClickListener {

    private final Runnable acao;

    Clicavel(Runnable acao) {
        this.acao = acao;
    }

    @Override
    public void clicked(InputEvent event, float x, float y) {
        acao.run();
    }

    @Override
    public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {
        super.enter(event, x, y, pointer, fromActor);
        if (pointer == -1) Gdx.graphics.setSystemCursor(Cursor.SystemCursor.Hand);
    }

    @Override
    public void exit(InputEvent event, float x, float y, int pointer, Actor toActor) {
        super.exit(event, x, y, pointer, toActor);
        if (pointer == -1) Gdx.graphics.setSystemCursor(Cursor.SystemCursor.Arrow);
    }
}