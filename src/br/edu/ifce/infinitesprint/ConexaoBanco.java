package br.edu.ifce.infinitesprint;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * Banco SQLite: um arquivo criado automaticamente no computador de quem joga.
 * Fica em C:\Users\NOME\.infinitesprint\infinite_sprint.db
 */
public final class ConexaoBanco {

    private static final File PASTA = new File(System.getProperty("user.home"), ".infinitesprint");
    private static final File ARQUIVO = new File(PASTA, "infinite_sprint.db");

    private static boolean inicializado = false;

    private ConexaoBanco() {
    }

    public static String caminho() {
        return ARQUIVO.getAbsolutePath();
    }

    private static Connection abrir() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver do SQLite não encontrado (adicione sqlite-jdbc no pom.xml).", e);
        }
        if (!PASTA.exists() && !PASTA.mkdirs()) {
            throw new SQLException("Não foi possível criar a pasta " + PASTA);
        }
        Properties p = new Properties();
        p.setProperty("foreign_keys", "true");
        p.setProperty("date_string_format", "yyyy-MM-dd HH:mm:ss");
        return DriverManager.getConnection("jdbc:sqlite:" + ARQUIVO.getAbsolutePath(), p);
    }

    public static Connection getConnection() throws SQLException {
        inicializarTabelas();
        return abrir();
    }

    private static synchronized void inicializarTabelas() throws SQLException {
        if (inicializado) return;
        try (Connection conn = abrir();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS jogadores (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  nome VARCHAR(60) NOT NULL UNIQUE COLLATE NOCASE," +
                    "  senha_hash VARCHAR(100)," +
                    "  avatar_id VARCHAR(10) NOT NULL DEFAULT '1'," +
                    "  som_ativo BOOLEAN NOT NULL DEFAULT 1," +
                    "  recorde_pontuacao INTEGER NOT NULL DEFAULT 0," +
                    "  total_partidas INTEGER NOT NULL DEFAULT 0," +
                    "  criado_em TIMESTAMP DEFAULT (datetime('now','localtime'))," +
                    "  atualizado_em TIMESTAMP DEFAULT (datetime('now','localtime'))" +
                    ")");

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS partidas (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  jogador_id INTEGER NOT NULL," +
                    "  avatar_utilizado VARCHAR(10) NOT NULL," +
                    "  pontuacao INTEGER NOT NULL DEFAULT 0," +
                    "  distancia_metros INTEGER NOT NULL DEFAULT 0," +
                    "  moedas_coletadas INTEGER NOT NULL DEFAULT 0," +
                    "  duracao_segundos INTEGER NOT NULL DEFAULT 0," +
                    "  data_partida TIMESTAMP DEFAULT (datetime('now','localtime'))," +
                    "  FOREIGN KEY (jogador_id) REFERENCES jogadores(id)" +
                    "    ON DELETE CASCADE ON UPDATE CASCADE" +
                    ")");

            // Bancos criados antes da senha: adiciona a coluna se ela ainda nao existir
            boolean temSenha = false;
            try (java.sql.ResultSet rs = stmt.executeQuery("PRAGMA table_info(jogadores)")) {
                while (rs.next()) {
                    if ("senha_hash".equalsIgnoreCase(rs.getString("name"))) temSenha = true;
                }
            }
            if (!temSenha) stmt.executeUpdate("ALTER TABLE jogadores ADD COLUMN senha_hash VARCHAR(100)");

            stmt.executeUpdate("CREATE INDEX IF NOT EXISTS idx_partidas_pontuacao ON partidas(pontuacao DESC, data_partida ASC)");
            stmt.executeUpdate("CREATE INDEX IF NOT EXISTS idx_jogadores_recorde ON jogadores(recorde_pontuacao DESC)");
            inicializado = true;
        }
    }
}