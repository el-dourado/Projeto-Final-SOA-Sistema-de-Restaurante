package br.com.restaurante.infraestrutura;

import org.flywaydb.core.Flyway;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Banco {
    private final String url;
    private final String usuario;
    private final String senha;

    public Banco(String url, String usuario, String senha) {
        this.url = url;
        this.usuario = usuario;
        this.senha = senha;
    }

    public static Banco configurarDoAmbiente() {
        String url = envOuPadrao(
                "RESTAURANTE_DB_URL",
                "jdbc:mysql://localhost:3306/restaurante?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo");
        String usuario = envOuPadrao("RESTAURANTE_DB_USER", "restaurante");
        String senha = envOuPadrao("RESTAURANTE_DB_PASSWORD", "12345678");
        Banco banco = new Banco(url, usuario, senha);
        banco.carregarDriver();
        return banco;
    }

    public void carregarDriver() {
        try {
            if (url.startsWith("jdbc:mysql:")) {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } else if (url.startsWith("jdbc:h2:")) {
                Class.forName("org.h2.Driver");
            }
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Driver JDBC nao encontrado para URL: " + url, e);
        }
    }

    public void migrar() {
        carregarDriver();
        Flyway.configure()
                .dataSource(url, usuario, senha)
                .locations("classpath:db/migration")
                .load()
                .migrate();
    }

    public Connection abrirConexao() throws SQLException {
        return DriverManager.getConnection(url, usuario, senha);
    }

    private static String envOuPadrao(String chave, String padrao) {
        String valor = System.getenv(chave);
        if (valor == null || valor.isBlank()) {
            valor = System.getProperty(chave);
        }
        return (valor == null || valor.isBlank()) ? padrao : valor.trim();
    }
}
