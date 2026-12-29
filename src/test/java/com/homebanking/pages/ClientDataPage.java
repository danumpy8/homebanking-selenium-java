package com.homebanking.pages;

import com.homebanking.support.TestContext;
import org.openqa.selenium.By;

public class ClientDataPage extends BasePage {

    private final By accounts = By.cssSelector("#client-accounts-list .account-info");
    private final By cards = By.cssSelector("#client-cards-list .card-info");

    public ClientDataPage(TestContext ctx) {
        super(ctx);
    }

    /** @param field name | dni | email | phone | address (sufijo del id client-*) */
    public By field(String field) {
        return By.id("client-" + field);
    }

    public By accounts() {
        return accounts;
    }

    public By cards() {
        return cards;
    }
}
