package com.autodrive.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String host = getEnvironment("DB_HOST", "localhost");
            String port = getEnvironment("DB_PORT", "3306");
            String database = getEnvironment("DB_NAME", "autodrive");
            String user = getEnvironment("DB_USER", "root");
            String password = getEnvironment("DB_PASSWORD", "");
            String url = "jdbc:mysql://" + host + ":" + port + "/" + database;

            return DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException e) {
            System.err.println("Database driver is unavailable.");
        } catch (SQLException e) {
            System.err.println("Unable to connect to the database.");
        }

        return null;
    }

    private static String getEnvironment(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty()
                ? defaultValue
                : value.trim();
    }
}