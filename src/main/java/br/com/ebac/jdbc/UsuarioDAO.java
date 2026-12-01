package br.com.ebac.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public int inserir(String nome, String email) throws SQLException {
        String sql = "INSERT INTO usuarios (nome, email) VALUES (?, ?)";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement statement = conexao.prepareStatement(sql)) {

            statement.setString(1, nome);
            statement.setString(2, email);

            return statement.executeUpdate();
        }
    }

    public int atualizarEmailPorNome(String nome, String novoEmail)
            throws SQLException {

        String sql = "UPDATE usuarios SET email = ? WHERE nome = ?";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement statement = conexao.prepareStatement(sql)) {

            statement.setString(1, novoEmail);
            statement.setString(2, nome);

            return statement.executeUpdate();
        }
    }

    public int excluirPorNome(String nome) throws SQLException {
        String sql = "DELETE FROM usuarios WHERE nome = ?";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement statement = conexao.prepareStatement(sql)) {

            statement.setString(1, nome);

            return statement.executeUpdate();
        }
    }

    public void consultarTodos() throws SQLException {
        String sql = "SELECT id, nome, email FROM usuarios ORDER BY id";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement statement = conexao.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            boolean encontrou = false;

            while (resultado.next()) {
                encontrou = true;

                System.out.printf(
                        "ID: %d - Nome: %s - Email: %s%n",
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("email")
                );
            }

            if (!encontrou) {
                System.out.println("Nenhum usuário cadastrado.");
            }
        }
    }
}