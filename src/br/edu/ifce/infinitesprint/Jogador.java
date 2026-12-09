package br.edu.ifce.infinitesprint;

import java.sql.Timestamp;

public class Jogador {
    private int id;
    private String nome;
    private String avatarId;
    private boolean somAtivo;
    private int recordePontuacao;
    private int totalPartidas;
    private Timestamp criadoEm;
    private Timestamp atualizadoEm;

    public Jogador() {
    }

    public Jogador(String nome, String avatarId, boolean somAtivo) {
        this.nome = nome;
        this.avatarId = avatarId;
        this.somAtivo = somAtivo;
    }

    public Jogador(int id, String nome, String avatarId, boolean somAtivo,
                   int recordePontuacao, int totalPartidas,
                   Timestamp criadoEm, Timestamp atualizadoEm) {
        this.id = id;
        this.nome = nome;
        this.avatarId = avatarId;
        this.somAtivo = somAtivo;
        this.recordePontuacao = recordePontuacao;
        this.totalPartidas = totalPartidas;
        this.criadoEm = criadoEm;
        this.atualizadoEm = atualizadoEm;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAvatarId() {
        return avatarId;
    }

    public void setAvatarId(String avatarId) {
        this.avatarId = avatarId;
    }

    public boolean isSomAtivo() {
        return somAtivo;
    }

    public void setSomAtivo(boolean somAtivo) {
        this.somAtivo = somAtivo;
    }

    public int getRecordePontuacao() {
        return recordePontuacao;
    }

    public void setRecordePontuacao(int recordePontuacao) {
        this.recordePontuacao = recordePontuacao;
    }

    public int getTotalPartidas() {
        return totalPartidas;
    }

    public void setTotalPartidas(int totalPartidas) {
        this.totalPartidas = totalPartidas;
    }

    public Timestamp getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(Timestamp criadoEm) {
        this.criadoEm = criadoEm;
    }

    public Timestamp getAtualizadoEm() {
        return atualizadoEm;
    }

    public void setAtualizadoEm(Timestamp atualizadoEm) {
        this.atualizadoEm = atualizadoEm;
    }
}