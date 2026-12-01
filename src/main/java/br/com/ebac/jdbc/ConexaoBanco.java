package br.com.ebac.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexaoBanco {

    private static final String URL =
            "jdbc:mysql://localhost:3307/ebac_modulo38";

    private ConexaoBanco() {
        // Impede a instanciação da classe utilitária.
    }

    public static Connection conectar() throws SQLException {
        String usuario = System.getenv("DB_USUARIO");
        String senha = System.getenv("DB_SENHA");

        if (usuario == null || usuario.isBlank() || senha == null) {
            throw new SQLException(
                    "Configure as variáveis DB_USUARIO e DB_SENHA."
            );
        }

        return DriverManager.getConnection(URL, usuario, senha);
    }
}