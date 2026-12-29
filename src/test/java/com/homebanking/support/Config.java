package com.homebanking.support;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.Properties;

/** Lee config.properties; se puede sobrescribir con -Pbrowser, -Pheadless y -PbaseUrl. */
public final class Config {

    private static final Properties PROPS = load();

    private Config() {
    }

    public static String get(String key) {
        return System.getProperty(key, PROPS.getProperty(key));
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static Duration timeout() {
        return Duration.ofMillis(Long.parseLong(get("timeoutMs")));
    }

    private static Properties load() {
        try (InputStream in = Config.class.getResourceAsStream("/config.properties")) {
            Properties props = new Properties();
            props.load(in);
            return props;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
