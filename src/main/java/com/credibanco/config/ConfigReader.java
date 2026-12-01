package com.credibanco.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException(
                        "No se encontró el archivo config.properties"
                );
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException(
                    "Error al cargar la configuración", e
            );
        }
    }
    private ConfigReader() {
    }
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}
