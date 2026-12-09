package br.edu.ifce.infinitesprint;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JogadorDAO {

    /** Nome existe, mas a senha digitada nao confere. */
    public static class SenhaIncorretaException extends Exception {
        private static final long serialVersionUID = 1L;
    }

    /**
     * Login com cadastro automatico: se o nome ainda nao existe, cria o jogador com essa senha;
     * se existe, confere a senha (jogadores antigos, sem senha, ficam com a senha digitada agora).
     */
    public Jogador autenticarOuCadastrar(String nome, String senha, String avatarPadrao, boolean somPadrao)
            throws SQLException, SenhaIncorretaException {
        Jogador jogador = buscarOuCriar(nome, avatarPadrao, somPadrao);
        String guardado = obterSenhaHash(jogador.getId());
        if (guardado == null || guardado.isEmpty()) {
            String sql = "UPDATE jogadores SET senha_hash = ? WHERE id = ?";
            try (Connection conn = ConexaoBanco.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, gerarHash(senha));
                ps.setInt(2, jogador.getId());
                ps.executeUpdate();
            }
        } else if (!conferirSenha(senha, guardado)) {
            throw new SenhaIncorretaException();
        }
        return jogador;
    }

    private String obterSenhaHash(int id) throws SQLException {
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT senha_hash FROM jogadores WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString(1) : null;
            }
        }
    }

    /** Formato guardado: salt:hash (SHA-256, em hexadecimal). */
    private static String gerarHash(String senha) {
        byte[] salt = new byte[16];
        new java.security.SecureRandom().nextBytes(salt);
        return hex(salt) + ":" + hex(sha256(salt, senha));
    }

    private static boolean conferirSenha(String senha, String guardado) {
        int p = guardado.indexOf(':');
        if (p < 0) return false;
        byte[] salt = new byte[p / 2];
        for (int i = 0; i < salt.length; i++) {
            salt[i] = (byte) Integer.parseInt(guardado.substring(2 * i, 2 * i + 2), 16);
        }
        return java.security.MessageDigest.isEqual(
                hex(sha256(salt, senha)).getBytes(), guardado.substring(p + 1).getBytes());
    }

    private static byte[] sha256(byte[] salt, String senha) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            md.update(salt);
            return md.digest(senha.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    private static String hex(byte[] b) {
        StringBuilder sb = new StringBuilder();
        for (byte x : b) sb.append(String.format("%02x", x));
        return sb.toString();
    }

    /**
     * Busca um jogador pelo nome; se não existir, cadastra e retorna o novo registro.
     */
    public Jogador buscarOuCriar(String nome, String avatarPadrao, boolean somPadrao) throws SQLException {
        String nomeLimpo = nome == null ? "" : nome.trim();
        if (nomeLimpo.isEmpty()) {
            throw new IllegalArgumentException("O nome do jogador não pode estar vazio.");
        }

        Jogador existente = buscarPorNome(nomeLimpo);
        if (existente != null) {
            return existente;
        }

        String sqlInsert = "INSERT INTO jogadores (nome, avatar_id, som_ativo) VALUES (?, ?, ?)";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nomeLimpo);
            ps.setString(2, (avatarPadrao == null || avatarPadrao.isBlank()) ? "1" : avatarPadrao.trim());
            ps.setBoolean(3, somPadrao);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return buscarPorId(rs.getInt(1));
                }
            }
        }

        Jogador criado = buscarPorNome(nomeLimpo);
        if (criado == null) {
            throw new SQLException("Falha ao recuperar jogador após inserção: " + nomeLimpo);
        }
        return criado;
    }

    public Jogador buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM jogadores WHERE id = ?";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearJogador(rs);
                }
            }
        }
        return null;
    }

    public Jogador buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT * FROM jogadores WHERE nome = ?";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearJogador(rs);
                }
            }
        }
        return null;
    }

    public boolean atualizarAvatar(int jogadorId, String avatarId) throws SQLException {
        String sql = "UPDATE jogadores SET avatar_id = ?, atualizado_em = datetime('now','localtime') WHERE id = ?";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, avatarId);
            ps.setInt(2, jogadorId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean atualizarSom(int jogadorId, boolean somAtivo) throws SQLException {
        String sql = "UPDATE jogadores SET som_ativo = ?, atualizado_em = datetime('now','localtime') WHERE id = ?";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, somAtivo);
            ps.setInt(2, jogadorId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean registrarResultadoPartida(int jogadorId, int pontuacaoPartida) throws SQLException {
        String sql = "UPDATE jogadores " +
                     "SET total_partidas = total_partidas + 1, " +
                     "    atualizado_em = datetime('now','localtime'), " +
                     "    recorde_pontuacao = MAX(recorde_pontuacao, ?) " +
                     "WHERE id = ?";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Math.max(0, pontuacaoPartida));
            ps.setInt(2, jogadorId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Jogador> listarRanking(int limite) throws SQLException {
        int lim = Math.max(1, Math.min(limite, 100));
        String sql = "SELECT * FROM jogadores ORDER BY recorde_pontuacao DESC, total_partidas ASC, nome ASC LIMIT ?";
        List<Jogador> lista = new ArrayList<>();

        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, lim);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearJogador(rs));
                }
            }
        }
        return lista;
    }

    private Jogador mapearJogador(ResultSet rs) throws SQLException {
        return new Jogador(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("avatar_id"),
                rs.getBoolean("som_ativo"),
                rs.getInt("recorde_pontuacao"),
                rs.getInt("total_partidas"),
                rs.getTimestamp("criado_em"),
                rs.getTimestamp("atualizado_em")
        );
    }
}