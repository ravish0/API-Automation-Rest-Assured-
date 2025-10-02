package com.Hotel.API.config;

import java.util.Properties;
import java.io.InputStream;

public class Configuration {
    private static Properties prop = new Properties();
    static {
        try (InputStream is = Configuration.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) prop.load(is);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static String get(String key) {
        return prop.getProperty(key);
    }
}
