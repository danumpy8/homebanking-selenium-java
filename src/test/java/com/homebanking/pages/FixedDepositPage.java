package com.homebanking.pages;

import com.homebanking.support.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;

public class FixedDepositPage extends BasePage {

    private final By source = By.id("deposit-source-account");
    private final By amount = By.id("deposit-amount");
    private final By term = By.id("deposit-term");
    private final By estimatedInterest = By.id("estimated-interest");
    private final By totalMaturity = By.id("total-maturity");
    private final By submit = By.cssSelector("#fixed-deposit-form button[type='submit']");
    private final By error = By.id("deposit-error");

    public FixedDepositPage(TestContext ctx) {
        super(ctx);
    }

    public void selectSource(String account) {
        selectByText(source, account);
    }

    public void fillAmount(String value) {
        fill(amount, value);
    }

    /** @param days 30 | 60 | 90 | 180 | 360 */
    public void selectTerm(String days) {
        selectByValue(term, days);
    }

    public void submit() {
        click(submit);
    }

    /** Plazo fijo activo cuyo monto (sin interés) es {@code amount}, p.ej. "5.432,00". */
    public By depositByAmount(String amount) {
        return By.xpath("//*[@id='active-deposits-list']//*[@class='deposit-item']"
                + "[.//*[contains(@class,'deposit-amount-display')][contains(.,'" + amount + "')]]");
    }

    public void cancelDeposit(String amount) {
        click(new ByChained(depositByAmount(amount), By.xpath(".//button[contains(.,'Cancelar')]")));
    }

    public boolean isAmountValid() {
        return isValid(amount);
    }

    public By estimatedInterest() {
        return estimatedInterest;
    }

    public By totalMaturity() {
        return totalMaturity;
    }

    public By error() {
        return error;
    }
}
