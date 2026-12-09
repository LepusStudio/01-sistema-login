package br.edu.ifce.infinitesprint;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** Infinite Sprint - telas iniciais (libGDX). */
public class Jogo extends Game {

    public static final int LARGURA = 640;
    public static final int ALTURA = 400;
    /** Personagens 1 a 4: menina branca, menina negra, menino branco, menino negro. */
    public static final int QTD_PERSONAGENS = 4;

    // Paleta
    static final Color COR_TURQUESA = rgb(0, 168, 150);
    static final Color COR_AZUL = rgb(58, 70, 124);
    static final Color COR_CINZA = rgb(110, 110, 124);
    static final Color COR_OURO = rgb(255, 205, 60);
    static final Color COR_CONTORNO = rgb(78, 30, 24);
    static final Color COR_CREME = rgb(255, 246, 214);
    static final Color COR_BORDA_ESCURA = rgb(40, 18, 18);

    public String nomeJogador = "";
    public String avatarEscolhido = "1";
    boolean somAtivo = true;

    // Banco de dados
    private final JogadorDAO jogadorDAO = new JogadorDAO();
    Jogador jogadorAtual;

    // Recursos compartilhados
    SpriteBatch batch;
    Pintor pintor;
    BitmapFont fonte;
    Texture fundo, fundoBorrado;
    Texture[] personagens;
    private Music musica;

    TelaBase telaLogin, telaSelecao, telaPersonalizacao, telaMenu, telaOpcoes;

    static Color rgb(int r, int g, int b) {
        return rgba(r, g, b, 255);
    }

    static Color rgba(int r, int g, int b, int a) {
        return new Color(r / 255f, g / 255f, b / 255f, a / 255f);
    }

    @Override
    public void create() {
        batch = new SpriteBatch();
        pintor = new Pintor();
        // mesma aparencia do Arial negrito 16 usado na versao Swing
        fonte = new BitmapFont(Gdx.files.internal("fonte.fnt"));

        fundo = carregar("fundo.png");
        fundoBorrado = carregar("fundo_borrado.png");
        personagens = new Texture[QTD_PERSONAGENS];
        for (int i = 0; i < QTD_PERSONAGENS; i++) personagens[i] = carregar("personagem" + (i + 1) + ".png");

        tocarMusicaFundo("musica.wav");

        telaLogin = new TelaLogin(this);
        telaSelecao = new TelaSelecao(this);
        telaPersonalizacao = new TelaPersonalizacao(this);
        telaMenu = new TelaMenu(this);
        telaOpcoes = new TelaOpcoes(this);
        setScreen(telaLogin);
    }

    private static Texture carregar(String nome) {
        Texture t = new Texture(Gdx.files.internal(nome));
        t.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        return t;
    }

    /** A musica e opcional: coloque musica.wav na pasta assets. */
    private void tocarMusicaFundo(String nome) {
        try {
            FileHandle arquivo = Gdx.files.internal(nome);
            if (arquivo.exists()) {
                musica = Gdx.audio.newMusic(arquivo);
                musica.setLooping(true);
                if (somAtivo) musica.play();
            }
        } catch (Exception e) {
            Gdx.app.log("Aviso", "Audio nao reproduzido.", e);
        }
    }

    /**
     * Login com cadastro automatico (nome novo = cria a conta). Devolve null se deu certo
     * ou a mensagem de erro para mostrar ao jogador.
     */
    String entrarJogador(String nome, String senha) {
        nomeJogador = nome;
        avatarEscolhido = "1";
        jogadorAtual = null;
        try {
            jogadorAtual = jogadorDAO.autenticarOuCadastrar(nome, senha, avatarEscolhido, somAtivo);
            avatarEscolhido = jogadorAtual.getAvatarId();
            definirSom(jogadorAtual.isSomAtivo());
            Gdx.app.log("Banco", "Jogador carregado de " + ConexaoBanco.caminho());
        } catch (JogadorDAO.SenhaIncorretaException e) {
            return "Senha incorreta!";
        } catch (Exception e) {
            // sem banco o jogo continua, so que nada sera salvo
            Gdx.app.error("Banco", "Nao foi possivel carregar o jogador.", e);
        }
        return null;
    }

    void salvarAvatar() {
        if (jogadorAtual == null) return;
        try {
            jogadorDAO.atualizarAvatar(jogadorAtual.getId(), avatarEscolhido);
        } catch (Exception e) {
            Gdx.app.error("Banco", "Nao foi possivel salvar o personagem.", e);
        }
    }

    void alternarSom() {
        definirSom(!somAtivo);
        if (jogadorAtual == null) return;
        try {
            jogadorDAO.atualizarSom(jogadorAtual.getId(), somAtivo);
        } catch (Exception e) {
            Gdx.app.error("Banco", "Nao foi possivel salvar o som.", e);
        }
    }

    private void definirSom(boolean ativo) {
        somAtivo = ativo;
        if (musica == null) return;
        if (somAtivo) musica.play();
        else musica.pause();
    }

    @Override
    public void dispose() {
        super.dispose();
        telaLogin.dispose();
        telaSelecao.dispose();
        telaPersonalizacao.dispose();
        telaMenu.dispose();
        telaOpcoes.dispose();
        if (musica != null) musica.dispose();
        for (Texture t : personagens) t.dispose();
        fundo.dispose();
        fundoBorrado.dispose();
        fonte.dispose();
        pintor.dispose();
        batch.dispose();
    }
}