package br.edu.ifce.infinitesprint;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PartidaDAO {

    private final JogadorDAO jogadorDAO = new JogadorDAO();

    /**
     * Registra uma partida em transação e atualiza recorde e total de partidas do jogador.
     */
    public int salvarPartida(Partida partida) throws SQLException {
        if (partida == null) {
            throw new IllegalArgumentException("Partida não pode ser nula.");
        }

        String sqlInsert = "INSERT INTO partidas " +
                           "(jogador_id, avatar_utilizado, pontuacao, distancia_metros, moedas_coletadas, duracao_segundos) " +
                           "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBanco.getConnection()) {
            boolean autoCommitAnterior = conn.getAutoCommit();
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, partida.getJogadorId());
                ps.setString(2, partida.getAvatarUtilizado());
                ps.setInt(3, Math.max(0, partida.getPontuacao()));
                ps.setInt(4, Math.max(0, partida.getDistanciaMetros()));
                ps.setInt(5, Math.max(0, partida.getMoedasColetadas()));
                ps.setInt(6, Math.max(0, partida.getDuracaoSegundos()));
                ps.executeUpdate();

                int idGerado = -1;
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        idGerado = rs.getInt(1);
                        partida.setId(idGerado);
                    }
                }

                String sqlUpdateJogador = "UPDATE jogadores " +
                                        "SET total_partidas = total_partidas + 1, " +
                                        "    atualizado_em = datetime('now','localtime'), " +
                                        "    recorde_pontuacao = MAX(recorde_pontuacao, ?) " +
                                        "WHERE id = ?";
                try (PreparedStatement psUpd = conn.prepareStatement(sqlUpdateJogador)) {
                    psUpd.setInt(1, Math.max(0, partida.getPontuacao()));
                    psUpd.setInt(2, partida.getJogadorId());
                    psUpd.executeUpdate();
                }

                conn.commit();
                return idGerado;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(autoCommitAnterior);
            }
        }
    }

    public List<Partida> listarMelhoresPartidas(int limite) throws SQLException {
        int lim = Math.max(1, Math.min(limite, 100));
        String sql = "SELECT p.*, j.nome AS nome_jogador " +
                     "FROM partidas p " +
                     "INNER JOIN jogadores j ON j.id = p.jogador_id " +
                     "ORDER BY p.pontuacao DESC, p.data_partida ASC LIMIT ?";

        List<Partida> lista = new ArrayList<>();
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, lim);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPartida(rs));
                }
            }
        }
        return lista;
    }

    public List<Partida> listarPartidasDoJogador(int jogadorId, int limite) throws SQLException {
        int lim = Math.max(1, Math.min(limite, 100));
        String sql = "SELECT p.*, j.nome AS nome_jogador " +
                     "FROM partidas p " +
                     "INNER JOIN jogadores j ON j.id = p.jogador_id " +
                     "WHERE p.jogador_id = ? " +
                     "ORDER BY p.data_partida DESC LIMIT ?";

        List<Partida> lista = new ArrayList<>();
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, jogadorId);
            ps.setInt(2, lim);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPartida(rs));
                }
            }
        }
        return lista;
    }

    public JogadorDAO getJogadorDAO() {
        return jogadorDAO;
    }

    private Partida mapearPartida(ResultSet rs) throws SQLException {
        Partida p = new Partida();
        p.setId(rs.getInt("id"));
        p.setJogadorId(rs.getInt("jogador_id"));
        p.setNomeJogador(rs.getString("nome_jogador"));
        p.setAvatarUtilizado(rs.getString("avatar_utilizado"));
        p.setPontuacao(rs.getInt("pontuacao"));
        p.setDistanciaMetros(rs.getInt("distancia_metros"));
        p.setMoedasColetadas(rs.getInt("moedas_coletadas"));
        p.setDuracaoSegundos(rs.getInt("duracao_segundos"));
        p.setDataPartida(rs.getTimestamp("data_partida"));
        return p;
    }
}