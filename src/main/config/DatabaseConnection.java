package main.config;

import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static Properties properties = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties() {
        File directory = new File(System.getProperty("user.dir"));
        for (int i = 0; i < 6 && directory != null; i++, directory = directory.getParentFile()) {
            File configFile = new File(directory, "config.properties");
            if (configFile.isFile()) {
                try (FileInputStream input = new FileInputStream(configFile)) {
                    properties.load(input);
                    return;
                } catch (IOException e) {
                    throw new ExceptionInInitializerError(
                            "No se pudo leer config.properties: " + e.getMessage());
                }
            }
        }
        System.out.println("No se encontró config.properties, se buscará en las variables de sistema.");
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
