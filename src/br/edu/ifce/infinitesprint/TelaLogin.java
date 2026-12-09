package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;

/**
 * Primeira tela: a pessoa informa nome e senha. Nome novo = cadastro automatico;
 * nome ja cadastrado = confere a senha. Os dados ficam no banco deste computador.
 */
class TelaLogin extends TelaBase {

    private final EstiloCampo estilo;
    private final TextField campoNome, campoSenha;

    TelaLogin(Jogo jogo) {
        super(jogo);
        vidro(170, 124, 300, 222);

        stage.addActor(new RotuloPixel(jogo, "BEM-VINDO AO", 3, Jogo.COR_CREME, 0, 20, Jogo.LARGURA));
        stage.addActor(new RotuloPixel(jogo, "INFINITE SPRINT!", 5, Jogo.COR_OURO, 0, 48, Jogo.LARGURA));
        stage.addActor(new RotuloPixel(jogo, "NOME:", 2, Jogo.COR_CREME, 190, 134, 260, false));
        stage.addActor(new RotuloPixel(jogo, "SENHA:", 2, Jogo.COR_CREME, 190, 210, 260, false));

        estilo = new EstiloCampo(jogo);
        campoNome = estilo.novo(190, 166, 20);
        campoSenha = estilo.novo(190, 242, 30);
        campoSenha.setPasswordMode(true);
        campoSenha.setPasswordCharacter('*');

        campoNome.addListener(new InputListener() {
            @Override
            public boolean keyDown(InputEvent event, int keycode) {
                if (keycode == Input.Keys.ENTER || keycode == Input.Keys.NUMPAD_ENTER) {
                    stage.setKeyboardFocus(campoSenha);
                    return true;
                }
                return false;
            }
        });
        campoSenha.addListener(new InputListener() {
            @Override
            public boolean keyDown(InputEvent event, int keycode) {
                if (keycode == Input.Keys.ENTER || keycode == Input.Keys.NUMPAD_ENTER) {
                    entrar();
                    return true;
                }
                return false;
            }
        });
        stage.addActor(campoNome);
        stage.addActor(campoSenha);

        stage.addActor(new BotaoPixel(jogo, "ENTRAR", Jogo.COR_TURQUESA, 250, 294, 140, 42, this::entrar));
    }

    private void entrar() {
        String nome = campoNome.getText().trim();
        String senha = campoSenha.getText();
        if (nome.isEmpty() || senha.isEmpty()) {
            Aviso.mostrar(jogo, stage, "AVISO", "Informe o nome e a senha!");
            return;
        }
        String erro = jogo.entrarJogador(nome, senha);
        if (erro == null) {
            jogo.setScreen(jogo.telaSelecao);
        } else {
            campoSenha.setText("");
            Aviso.mostrar(jogo, stage, "AVISO", erro);
        }
    }

    @Override
    public void show() {
        super.show();
        campoNome.setText("");
        campoSenha.setText("");
        stage.setKeyboardFocus(campoNome);
    }

    @Override
    public void dispose() {
        super.dispose();
        estilo.dispose();
    }
}