package com.homebanking.pages;

import com.homebanking.support.TestContext;
import org.openqa.selenium.By;

import java.util.Map;

public class DashboardPage extends BasePage {

    private static final Map<String, String> ACCOUNT_KEYS = Map.of(
            "Cuenta Corriente", "checking",
            "Caja de Ahorro", "savings",
            "Tarjeta de Crédito", "credit");

    private final By userName = By.id("user-name");
    private final By logoutButton = By.id("logout-btn");
    private final By resetButton = By.id("reset-demo-btn");
    private final By transactions = By.cssSelector("#recent-transactions .transaction-item");

    public DashboardPage(TestContext ctx) {
        super(ctx);
    }

    public By userName() {
        return userName;
    }

    public void logout() {
        click(logoutButton);
    }

    public void resetBalances() {
        click(resetButton);
    }

    public By balance(String accountName) {
        return By.cssSelector("[data-balance='" + ACCOUNT_KEYS.get(accountName) + "'] .balance-amount");
    }

    public void toggleBalance(String accountName) {
        click(By.cssSelector(".toggle-balance[data-account='" + ACCOUNT_KEYS.get(accountName) + "']"));
    }

    public By transactions() {
        return transactions;
    }
}
