package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {
    private static final String URL = "jdbc:postgresql://aws-0-us-west-2.pooler.supabase.com:5432/postgres?sslmode=require";
    private static final String USER = "postgres.ocgcybhvjhidclurwrzw";
    private static final String PASSWORD = "Agendafacil123";

    public static Connection getConexao() {
        try {
            // Apenas abre e retorna a conexão. Quem chamar é responsável por fechar.
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectado ao Supabase com sucesso!");
            return conn;
        } catch (SQLException e) {
            System.out.println("Erro detalhado: " + e.getMessage());
            return null;
        }
    }
}