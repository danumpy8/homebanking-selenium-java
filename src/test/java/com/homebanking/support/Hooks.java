package com.homebanking.support;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    private final TestContext ctx;

    public Hooks(TestContext ctx) {
        this.ctx = ctx;
    }

    /** Si el escenario falla adjunta un screenshot (Allure lo toma vía el plugin de Cucumber). */
    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                byte[] png = ((TakesScreenshot) ctx.driver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", "Screenshot - " + scenario.getName());
            }
        } finally {
            ctx.close();
        }
    }
}
