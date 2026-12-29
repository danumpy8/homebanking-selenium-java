package com.homebanking.support;

import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Estado de un escenario. PicoContainer crea una instancia nueva por escenario y la inyecta. */
public class TestContext {

    private final Path downloadDir = createDownloadDir();
    private final WebDriver driver = DriverFactory.create(downloadDir);
    private final FluentWait<WebDriver> wait = new WebDriverWait(driver, Config.timeout())
            // Si la página se redibuja o algo tapa el elemento, se reintenta en vez de fallar
            .ignoreAll(List.of(StaleElementReferenceException.class, ElementNotInteractableException.class));

    public WebDriver driver() {
        return driver;
    }

    /** Espera explícita compartida: Selenium no espera por sí solo. */
    public FluentWait<WebDriver> waitFor() {
        return wait;
    }

    public Path downloadDir() {
        return downloadDir;
    }

    public void close() {
        driver.quit();
    }

    private static Path createDownloadDir() {
        try {
            Path parent = Files.createDirectories(Path.of("build", "downloads").toAbsolutePath());
            return Files.createTempDirectory(parent, "scenario-");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
