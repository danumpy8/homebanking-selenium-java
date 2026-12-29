package com.homebanking.pages;

import com.homebanking.support.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;

public class LoanPage extends BasePage {

    private final By destination = By.id("loan-destination-account");
    private final By amount = By.id("loan-amount");
    private final By installments = By.id("loan-installments");
    private final By submit = By.cssSelector("#loan-form button[type='submit']");

    public LoanPage(TestContext ctx) {
        super(ctx);
    }

    public void selectDestination(String account) {
        selectByText(destination, account);
    }

    public void fillAmount(String value) {
        fill(amount, value);
    }

    /** @param count 6 | 12 | 18 | 24 */
    public void selectInstallments(String count) {
        selectByValue(installments, count);
    }

    public void submit() {
        click(submit);
    }

    /** Préstamo activo cuyo capital es {@code amount}, p.ej. "12.345,00". */
    public By loanByAmount(String amount) {
        return By.xpath("//*[@id='active-loans-list']//*[@class='deposit-item']"
                + "[.//*[contains(@class,'deposit-amount-display')][contains(.,'" + amount + "')]]");
    }

    /** @param action "Desistir" | "Pagar Total" */
    public void clickOnLoan(String amount, String action) {
        click(new ByChained(loanByAmount(amount), By.xpath(".//button[contains(.,'" + action + "')]")));
    }

    public boolean isAmountValid() {
        return isValid(amount);
    }
}
