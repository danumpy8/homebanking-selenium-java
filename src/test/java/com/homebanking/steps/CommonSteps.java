package com.homebanking.steps;

import com.homebanking.pages.DashboardPage;
import com.homebanking.pages.LoginPage;
import com.homebanking.support.Config;
import com.homebanking.support.Expect;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/** Pasos reutilizados por varias funcionalidades: sesión, menú, modal y notificaciones. */
public class CommonSteps {

    private final LoginPage login;
    private final DashboardPage dashboard;
    private final Expect expect;

    public CommonSteps(LoginPage login, DashboardPage dashboard, Expect expect) {
        this.login = login;
        this.dashboard = dashboard;
        this.expect = expect;
    }

    @Given("el usuario inició sesión")
    public void userIsLoggedIn() {
        login.open();
        login.login(Config.get("user"), Config.get("password"));
        expect.visible(dashboard.userName());
    }

    @When("el usuario navega a {string}")
    public void navigateTo(String menuOption) {
        expect.hasClass(dashboard.goTo(menuOption), "active");
    }

    @When("el usuario confirma la operación")
    public void confirm() {
        dashboard.confirmModal();
    }

    @When("el usuario cancela la operación")
    public void cancel() {
        dashboard.cancelModal();
    }

    @Then("se muestra el modal {string}")
    public void modalIsShown(String title) {
        expect.visible(dashboard.modal());
        expect.text(dashboard.modalTitle(), title);
    }

    @Then("el modal de confirmación se cierra")
    public void modalIsClosed() {
        expect.hidden(dashboard.modal());
    }

    @Then("se muestra el mensaje {string}")
    public void toastIsShown(String message) {
        expect.containsText(dashboard.toast(), message);
    }
}
