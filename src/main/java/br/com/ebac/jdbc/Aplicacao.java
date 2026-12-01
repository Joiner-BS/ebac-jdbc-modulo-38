package br.com.ebac.jdbc;

import java.sql.SQLException;

public class Aplicacao {

    public static void main(String[] args) {
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        try {
            System.out.println("=== INSERÇÃO ===");

            int inseridos = usuarioDAO.inserir(
                    "Ana Souza", "ana@example.com"
            );
            System.out.println("Usuários inseridos: " + inseridos);

            inseridos = usuarioDAO.inserir(
                    "Bruno Lima", "bruno@example.com"
            );
            System.out.println("Usuários inseridos: " + inseridos);

            System.out.println("\n=== CONSULTA APÓS INSERÇÃO ===");
            usuarioDAO.consultarTodos();

            System.out.println("\n=== ATUALIZAÇÃO DO EMAIL ===");

            int atualizados = usuarioDAO.atualizarEmailPorNome(
                    "Ana Souza", "ana.souza@example.com"
            );
            System.out.println("Usuários atualizados: " + atualizados);

            usuarioDAO.consultarTodos();

            System.out.println("\n=== EXCLUSÃO ===");

            int excluidos = usuarioDAO.excluirPorNome("Bruno Lima");
            System.out.println("Usuários excluídos: " + excluidos);

            System.out.println("\n=== CONSULTA FINAL ===");
            usuarioDAO.consultarTodos();

        } catch (SQLException e) {
            System.err.println(
                    "Erro ao executar as operações no banco: "
                            + e.getMessage()
            );
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println("Código do erro: " + e.getErrorCode());
        }
    }
}