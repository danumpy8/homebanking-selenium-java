package com.homebanking.pages;

import com.homebanking.support.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;

/** Elementos compartidos por todas las vistas y acciones con espera. */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final FluentWait<WebDriver> wait;

    protected BasePage(TestContext ctx) {
        this.driver = ctx.driver();
        this.wait = ctx.waitFor();
    }

    /** Navega desde el menú lateral y devuelve la sección mostrada. */
    public By goTo(String menuOption) {
        By item = By.xpath("//li[contains(@class,'menu-item')][contains(.,'" + menuOption + "')]");
        String view = visible(item).getDomAttribute("data-view");
        click(item);
        return By.id(view + "-section");
    }

    public By modal() {
        return By.cssSelector("#modal.show");
    }

    public By modalTitle() {
        return By.id("modal-title");
    }

    public By modalBody() {
        return By.id("modal-body");
    }

    public void confirmModal() {
        click(By.cssSelector("#modal.show #modal-confirm"));
    }

    public void cancelModal() {
        click(By.cssSelector("#modal.show #modal-cancel"));
    }

    public By toast() {
        return By.cssSelector("#toast-container .toast:last-child .toast-message");
    }

    protected WebElement visible(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected void click(By by) {
        wait.until(d -> {
            WebElement element = ExpectedConditions.elementToBeClickable(by).apply(d);
            if (element == null) return false;
            element.click();
            return true;
        });
    }

    protected void fill(By by, String value) {
        WebElement input = visible(by);
        input.clear();
        input.sendKeys(value);
    }

    /** Selecciona la opción cuyo texto contiene {@code text} (las etiquetas incluyen saldos dinámicos). */
    protected void selectByText(By by, String text) {
        wait.until(d -> {
            new Select(d.findElement(by)).selectByContainsVisibleText(text);
            return true;
        });
    }

    protected void selectByValue(By by, String value) {
        new Select(visible(by)).selectByValue(value);
    }

    /** Validación nativa del navegador (min, max, required). */
    protected boolean isValid(By by) {
        return (Boolean) ((JavascriptExecutor) driver).executeScript("return arguments[0].checkValidity()", visible(by));
    }
}
