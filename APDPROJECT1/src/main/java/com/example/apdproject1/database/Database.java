package com.example.apdproject1.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String DB_URL = "jdbc:sqlite:C:/Users/jaine/OneDrive/Desktop/hotel.db"; // ✅ Absolute path

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.out.println("⚠️ SQLite JDBC driver not found.");
        }
        return DriverManager.getConnection(DB_URL);
    }
}
