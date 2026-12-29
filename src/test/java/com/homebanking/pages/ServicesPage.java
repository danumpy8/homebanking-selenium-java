package com.homebanking.pages;

import com.homebanking.support.TestContext;
import org.openqa.selenium.By;

import java.nio.file.Path;

public class ServicesPage extends BasePage {

    private final Path downloadDir;

    private final By service = By.id("service-select");
    private final By details = By.id("service-details");
    private final By serviceName = By.id("service-name-display");
    private final By company = By.id("service-company-display");
    private final By amount = By.id("service-amount");
    private final By account = By.id("service-account");
    private final By submit = By.cssSelector("#service-payment-form button[type='submit']");
    private final By success = By.className("payment-success-msg");
    private final By downloadReceipt = By.id("download-receipt-pdf");

    public ServicesPage(TestContext ctx) {
        super(ctx);
        this.downloadDir = ctx.downloadDir();
    }

    public void selectService(String name) {
        selectByText(service, name);
    }

    public void selectAccount(String accountName) {
        selectByText(account, accountName);
    }

    public void fillAmount(String value) {
        fill(amount, value);
    }

    public void submit() {
        click(submit);
    }

    /** Selenium no avisa de las descargas: se espera a que el PDF aparezca en la carpeta del escenario. */
    public String downloadReceipt() {
        click(downloadReceipt);
        return wait.until(d -> {
            String[] files = downloadDir.toFile().list((dir, name) -> name.endsWith(".pdf"));
            return files != null && files.length > 0 ? files[0] : null;
        });
    }

    public By details() {
        return details;
    }

    public By serviceName() {
        return serviceName;
    }

    public By company() {
        return company;
    }

    public By amount() {
        return amount;
    }

    public By success() {
        return success;
    }
}
