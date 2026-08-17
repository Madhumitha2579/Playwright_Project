package Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try {
            FileInputStream file = new FileInputStream(
                    "src/main/resources/config.properties");

            properties.load(file);
            file.close();

        } catch (IOException e) {
            throw new RuntimeException("Unable to load config.properties", e);
        }
    }

    public static String getBrowser() {
        return properties.getProperty("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("headless"));
    }

    public static String getBaseUrl() {
        return properties.getProperty("baseUrl");
    }

    public static int getTimeout() {
        return Integer.parseInt(properties.getProperty("timeout"));
    }

    public static int getSlowMo() {
        return Integer.parseInt(properties.getProperty("slowMo"));
    }

    public static boolean isVideoEnabled() {
        return Boolean.parseBoolean(properties.getProperty("video"));
    }

    public static boolean isTraceEnabled() {
        return Boolean.parseBoolean(properties.getProperty("trace"));
    }
    public static boolean isMaximized() {
        return Boolean.parseBoolean(properties.getProperty("maximize"));
    }
    public static boolean isScreenshotEnabled() {
        return Boolean.parseBoolean(properties.getProperty("screenshot"));
    }
}