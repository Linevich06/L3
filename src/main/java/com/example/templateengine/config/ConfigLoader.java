package com.example.templateengine.config;

import java.io.*;
import java.util.Properties;

/**
 * Загрузчик конфигурационного файла app.properties
 */
public class ConfigLoader {
    public static Properties load(String path) throws IOException {
        Properties props = new Properties();
        try (InputStream is = new FileInputStream(path)) {
            props.load(is);
        }
        return props;
    }
}
