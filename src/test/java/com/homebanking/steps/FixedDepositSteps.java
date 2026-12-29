package com.homebanking.steps;

import com.homebanking.pages.FixedDepositPage;
import com.homebanking.support.Expect;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class FixedDepositSteps {

    private final FixedDepositPage deposit;
    private final Expect expect;

    public FixedDepositSteps(FixedDepositPage deposit, Expect expect) {
        this.deposit = deposit;
        this.expect = expect;
    }

    @When("el usuario simula un plazo fijo de {string} a {string} días")
    public void simulate(String amount, String days) {
        deposit.fillAmount(amount);
        deposit.selectTerm(days);
    }

    @When("el usuario constituye un plazo fijo desde {string} por {string} a {string} días")
    public void create(String account, String amount, String days) {
        deposit.selectSource(account);
        simulate(amount, days);
        deposit.submit();
    }

    @When("el usuario cancela el plazo fijo de {string}")
    public void cancel(String amount) {
        deposit.cancelDeposit(amount);
    }

    @Then("el interés estimado es {string} y el total al vencimiento {string}")
    public void interestIs(String interest, String total) {
        expect.containsText(deposit.estimatedInterest(), interest);
        expect.containsText(deposit.totalMaturity(), total);
    }

    @Then("se lista un plazo fijo activo de {string}")
    public void depositIsListed(String amount) {
        expect.count(deposit.depositByAmount(amount), 1);
    }

    @Then("ya no se lista el plazo fijo de {string}")
    public void depositIsNotListed(String amount) {
        expect.count(deposit.depositByAmount(amount), 0);
    }

    @Then("se muestra el error de plazo fijo {string}")
    public void errorIsShown(String message) {
        expect.containsText(deposit.error(), message);
    }

    @Then("el monto del plazo fijo es inválido")
    public void amountIsInvalid() {
        assertThat(deposit.isAmountValid()).isFalse();
        expect.hidden(deposit.modal());
    }
}
