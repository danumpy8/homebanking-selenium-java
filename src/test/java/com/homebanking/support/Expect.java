package com.homebanking.support;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Comprobaciones que reintentan hasta cumplirse. En Playwright esto ya viene hecho con assertThat(locator). */
public class Expect {

    private final TestContext ctx;

    public Expect(TestContext ctx) {
        this.ctx = ctx;
    }

    public void visible(By by) {
        check(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public void hidden(By by) {
        check(ExpectedConditions.invisibilityOfElementLocated(by));
    }

    public void text(By by, String text) {
        check(ExpectedConditions.textToBe(by, text));
    }

    public void containsText(By by, String text) {
        check(ExpectedConditions.textToBePresentInElementLocated(by, text));
    }

    public void value(By by, String value) {
        check(ExpectedConditions.domPropertyToBe(ctx.driver().findElement(by), "value", value));
    }

    public void hasClass(By by, String cssClass) {
        check(ExpectedConditions.attributeContains(by, "class", cssClass));
    }

    public void count(By by, int count) {
        check(ExpectedConditions.numberOfElementsToBe(by, count));
    }

    private void check(ExpectedCondition<?> condition) {
        ctx.waitFor().until(condition);
    }
}
