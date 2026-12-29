package com.homebanking.steps;

import com.homebanking.pages.DashboardPage;
import com.homebanking.support.Expect;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DashboardSteps {

    private final DashboardPage dashboard;
    private final Expect expect;

    public DashboardSteps(DashboardPage dashboard, Expect expect) {
        this.dashboard = dashboard;
        this.expect = expect;
    }

    @When("el usuario oculta el saldo de {string}")
    public void hideBalance(String account) {
        dashboard.toggleBalance(account);
    }

    @When("el usuario restablece los saldos")
    public void resetBalances() {
        dashboard.resetBalances();
    }

    @Then("el saldo de {string} es {string}")
    public void balanceIs(String account, String amount) {
        expect.containsText(dashboard.balance(account), amount);
    }

    @Then("el saldo de {string} está oculto")
    public void balanceIsHidden(String account) {
        expect.hasClass(dashboard.balance(account), "hidden-balance");
    }

    @Then("se listan {int} movimientos recientes")
    public void recentTransactions(int count) {
        expect.count(dashboard.transactions(), count);
    }
}
