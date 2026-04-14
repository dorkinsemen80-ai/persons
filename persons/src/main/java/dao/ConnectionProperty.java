package dao;

import java.io.IOException;
import java.util.Properties;

public class ConnectionProperty {
    public static final String CONFIG_NAME = "config.properties";
    public static final Properties PROPERTY_CONFIG = new Properties();

    static {
        try {
            // Загружаем из classpath (папка src/main/resources)
            PROPERTY_CONFIG.load(ConnectionProperty.class.getClassLoader().getResourceAsStream(CONFIG_NAME));
        } catch (IOException e) {
            System.err.println("Не удалось загрузить config.properties!");
            System.err.println("Путь для поиска: " + CONFIG_NAME);
            e.printStackTrace();
        }
    }

    public static String getProperty(String property) {
        return PROPERTY_CONFIG.getProperty(property);
    }
}