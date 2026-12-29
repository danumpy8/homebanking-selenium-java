package com.homebanking.steps;

import com.homebanking.pages.LoanPage;
import com.homebanking.support.Expect;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class LoanSteps {

    private final LoanPage loan;
    private final Expect expect;

    public LoanSteps(LoanPage loan, Expect expect) {
        this.loan = loan;
        this.expect = expect;
    }

    @When("el usuario solicita un préstamo de {string} en {string} cuotas acreditado en {string}")
    public void request(String amount, String installments, String account) {
        loan.selectDestination(account);
        loan.fillAmount(amount);
        loan.selectInstallments(installments);
        loan.submit();
    }

    @When("el usuario elige {string} en el préstamo de {string}")
    public void actionOnLoan(String action, String amount) {
        loan.clickOnLoan(amount, action);
    }

    @Then("se lista un préstamo activo de {string}")
    public void loanIsListed(String amount) {
        expect.count(loan.loanByAmount(amount), 1);
    }

    @Then("ya no se lista el préstamo de {string}")
    public void loanIsNotListed(String amount) {
        expect.count(loan.loanByAmount(amount), 0);
    }

    @Then("el monto del préstamo es inválido")
    public void amountIsInvalid() {
        assertThat(loan.isAmountValid()).isFalse();
        expect.hidden(loan.modal());
    }
}
