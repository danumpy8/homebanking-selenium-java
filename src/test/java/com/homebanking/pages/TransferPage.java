package com.homebanking.pages;

import com.homebanking.support.TestContext;
import org.openqa.selenium.By;

public class TransferPage extends BasePage {

    private final By type = By.id("transfer-type");
    private final By source = By.id("source-account");
    private final By ownDestination = By.id("destination-own-account");
    private final By thirdPartyDestination = By.id("destination-account-number");
    private final By amount = By.id("transfer-amount");
    private final By submit = By.cssSelector("#transfer-form button[type='submit']");
    private final By error = By.id("transfer-error");

    public TransferPage(TestContext ctx) {
        super(ctx);
    }

    /** @param typeLabel "Entre mis cuentas" | "A terceros" */
    public void selectType(String typeLabel) {
        selectByText(type, typeLabel);
    }

    public void selectSource(String account) {
        selectByText(source, account);
    }

    public void selectOwnDestination(String account) {
        selectByText(ownDestination, account);
    }

    public void fillThirdPartyDestination(String cbuOrAlias) {
        fill(thirdPartyDestination, cbuOrAlias);
    }

    public void fillAmount(String value) {
        fill(amount, value);
    }

    public void submit() {
        click(submit);
    }

    public By error() {
        return error;
    }
}
