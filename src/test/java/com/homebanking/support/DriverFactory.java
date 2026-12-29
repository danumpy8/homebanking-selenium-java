package com.homebanking.support;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.nio.file.Path;
import java.util.Map;

/** Abre el navegador configurado. Selenium Manager descarga solo el driver (chromedriver, msedgedriver). */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create(Path downloadDir) {
        return switch (Config.get("browser")) {
            case "edge" -> new EdgeDriver(configure(new EdgeOptions(), downloadDir));
            default -> new ChromeDriver(configure(new ChromeOptions(), downloadDir));
        };
    }

    private static <T extends ChromiumOptions<T>> T configure(T options, Path downloadDir) {
        options.addArguments("--window-size=1440,900");
        if (Config.headless()) options.addArguments("--headless=new");
        options.setExperimentalOption("prefs", Map.of(
                "download.default_directory", downloadDir.toString(),
                // Sin los avisos de guardar contraseña y de contraseña filtrada, que tapan la página
                "credentials_enable_service", false,
                "profile.password_manager_leak_detection", false));
        return options;
    }
}
