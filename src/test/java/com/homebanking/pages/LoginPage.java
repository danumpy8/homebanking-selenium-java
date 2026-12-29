package com.homebanking.pages;

import com.homebanking.support.Config;
import com.homebanking.support.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By rememberMe = By.id("remember-me");
    private final By loginButton = By.id("login-btn");
    private final By loadingButton = By.cssSelector("#login-btn.loading");
    private final By error = By.id("login-error");
    private final By view = By.id("login-view");

    public LoginPage(TestContext ctx) {
        super(ctx);
    }

    public void open() {
        driver.get(Config.get("baseUrl"));
    }

    public void reload() {
        driver.navigate().refresh();
    }

    public void login(String user, String pass) {
        fill(username, user);
        fill(password, pass);
        click(loginButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingButton));
    }

    public void checkRememberMe() {
        click(rememberMe);
    }

    public By error() {
        return error;
    }

    public By view() {
        return view;
    }
}
