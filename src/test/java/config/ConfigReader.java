package config;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class ConfigReader {

    private static final ConfigReader instance = new ConfigReader();

    private final Properties properties = new Properties();

    private ConfigReader() {

        String env = System.getProperty("env", "qa");

        String filePath = "config/" + env + ".properties";

        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream(filePath)) {

            if (input == null) {
                throw new IllegalStateException("Configuration file not found: " + filePath);
            }

            properties.load(input);

        } catch (IOException e) {
            throw new IllegalStateException("Failed to load configuration", e);
        }
    }

    public static ConfigReader getInstance() {
        return instance;
    }

   public String getProperty(String key) {

        String value = System.getProperty(key);

        if (value == null) {
            value = System.getenv(
                key.toUpperCase(java.util.Locale.ROOT).replace(".", "_")
            );
        }

        if (value == null) {
            value = properties.getProperty(key);
        }

        if (value == null) {
            throw new IllegalArgumentException(
                "Configuration property not found: " + key
            );
        }

        return value;
    }
}