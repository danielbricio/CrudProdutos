package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    // Caminho (URL) para o banco de dados SQLite
    private static final String URL = "jdbc:sqlite:database/app.db";

    // Método estático para obter uma conexão
    public static Connection getConnection() {
        try {
            // Retorna uma conexão ativa com o banco
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            // Se der erro, imprime no console e retorna null
            System.out.println("Erro ao conectar com o banco: " + e.getMessage());
            return null;
        }
    }
}