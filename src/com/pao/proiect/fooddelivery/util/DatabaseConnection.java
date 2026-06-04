package com.pao.proiect.fooddelivery.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static Connection connection = null;
    private DatabaseConnection() {}

    public static synchronized Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Properties props = new Properties();
                props.load(new FileInputStream("D:\\facultate\\proiect\\platforma_delivery\\resources\\db.properties"));
                connection = DriverManager.getConnection(
                        props.getProperty("db.url"), props.getProperty("db.user"), props.getProperty("db.password")
                );
            }
        } catch (IOException | SQLException e) {
            throw new RuntimeException("Eroare la conectarea DB: " + e.getMessage());
        }
        return connection;
    }
}