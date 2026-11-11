package main.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static Properties properties = new Properties();

    static {
        try (FileInputStream input = new FileInputStream("config.properties")) {
            properties.load(input);
        } catch (IOException e) {
            System.out.println("No se encontró el archivo config.properties, se buscará en las variables de sistema.");
        }
    }

    private static String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key);
        if (value == null) {
            value = System.getenv(key);
        }
        return value != null ? value : defaultValue;
    }

    public static Connection getConnection() {
        Connection cn = null;
        try {
            // Leemos los valores de forma segura (con valores por defecto opcionales)
            String url = getProperty("DB_URL", "jdbc:mysql://localhost:3306/sgpeluqueria");
            String user = getProperty("DB_USER", "root");
            String password = getProperty("DB_PASSWORD", "");

            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(url, user, password);      
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        }
        return cn;
    }
}
