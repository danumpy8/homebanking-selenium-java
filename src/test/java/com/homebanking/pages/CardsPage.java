package com.homebanking.pages;

import com.homebanking.support.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

public class CardsPage extends BasePage {

    private final By account = By.id("card-account-select");
    private final By generateButton = By.id("generate-card-btn");
    private final By cards = By.cssSelector("#virtual-cards-list .premium-virtual-card");
    private final By emptyState = By.cssSelector("#virtual-cards-list .empty-state");

    public CardsPage(TestContext ctx) {
        super(ctx);
    }

    public void selectAccount(String accountName) {
        selectByText(account, accountName);
    }

    public void generate() {
        click(generateButton);
    }

    /** Los botones de la tarjeta solo aparecen al pasar el mouse; Playwright lo hace solo al hacer clic. */
    public void deleteFirstCard() {
        new Actions(driver).moveToElement(visible(cards)).perform();
        click(By.cssSelector("#virtual-cards-list .btn-delete-card"));
    }

    public By cards() {
        return cards;
    }

    public int cardsCount() {
        return driver.findElements(cards).size();
    }

    public By cardStatus() {
        return By.cssSelector("#virtual-cards-list .card-status-badge");
    }

    public By emptyState() {
        return emptyState;
    }

    public By generateButton() {
        return generateButton;
    }
}
