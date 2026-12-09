package br.edu.ifce.infinitesprint;

import java.sql.Timestamp;

public class Partida {
    private int id;
    private int jogadorId;
    private String nomeJogador;
    private String avatarUtilizado;
    private int pontuacao;
    private int distanciaMetros;
    private int moedasColetadas;
    private int duracaoSegundos;
    private Timestamp dataPartida;

    public Partida() {
    }

    public Partida(int jogadorId, String avatarUtilizado, int pontuacao,
                   int distanciaMetros, int moedasColetadas, int duracaoSegundos) {
        this.jogadorId = jogadorId;
        this.avatarUtilizado = avatarUtilizado;
        this.pontuacao = pontuacao;
        this.distanciaMetros = distanciaMetros;
        this.moedasColetadas = moedasColetadas;
        this.duracaoSegundos = duracaoSegundos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getJogadorId() {
        return jogadorId;
    }

    public void setJogadorId(int jogadorId) {
        this.jogadorId = jogadorId;
    }

    public String getNomeJogador() {
        return nomeJogador;
    }

    public void setNomeJogador(String nomeJogador) {
        this.nomeJogador = nomeJogador;
    }

    public String getAvatarUtilizado() {
        return avatarUtilizado;
    }

    public void setAvatarUtilizado(String avatarUtilizado) {
        this.avatarUtilizado = avatarUtilizado;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public void setPontuacao(int pontuacao) {
        this.pontuacao = pontuacao;
    }

    public int getDistanciaMetros() {
        return distanciaMetros;
    }

    public void setDistanciaMetros(int distanciaMetros) {
        this.distanciaMetros = distanciaMetros;
    }

    public int getMoedasColetadas() {
        return moedasColetadas;
    }

    public void setMoedasColetadas(int moedasColetadas) {
        this.moedasColetadas = moedasColetadas;
    }

    public int getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public void setDuracaoSegundos(int duracaoSegundos) {
        this.duracaoSegundos = duracaoSegundos;
    }

    public Timestamp getDataPartida() {
        return dataPartida;
    }

    public void setDataPartida(Timestamp dataPartida) {
        this.dataPartida = dataPartida;
    }
}