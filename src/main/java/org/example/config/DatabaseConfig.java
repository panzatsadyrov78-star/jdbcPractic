package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    private static final String url = "jdbc:postgresql://localhost:5433/postgres";
    private static final String username = "postgres";
    private static final String possword = "1234";

    public static Connection getConnection() {
        Connection connection;
        try {
            connection = DriverManager.getConnection(url, username, possword);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return connection;

    }
}
