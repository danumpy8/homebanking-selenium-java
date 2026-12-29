package com.homebanking.steps;

import com.homebanking.pages.DashboardPage;
import com.homebanking.pages.LoginPage;
import com.homebanking.support.Config;
import com.homebanking.support.Expect;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private final LoginPage login;
    private final DashboardPage dashboard;
    private final Expect expect;

    public LoginSteps(LoginPage login, DashboardPage dashboard, Expect expect) {
        this.login = login;
        this.dashboard = dashboard;
        this.expect = expect;
    }

    @Given("el usuario está en la página de login")
    public void openLogin() {
        login.open();
    }

    @When("el usuario ingresa con las credenciales válidas")
    public void loginWithValidCredentials() {
        login.login(Config.get("user"), Config.get("password"));
    }

    @When("el usuario ingresa con las credenciales válidas recordando la sesión")
    public void loginRemembering() {
        login.checkRememberMe();
        loginWithValidCredentials();
    }

    @When("el usuario ingresa con usuario {string} y contraseña {string}")
    public void loginWith(String user, String password) {
        login.login(user, password);
    }

    @When("el usuario ingresa {int} veces con usuario {string} y contraseña {string}")
    public void loginTimes(int times, String user, String password) {
        for (int i = 0; i < times; i++) {
            login.login(user, password);
        }
    }

    @When("el usuario recarga la página")
    public void reload() {
        login.reload();
    }

    @When("el usuario cierra sesión")
    public void logout() {
        dashboard.logout();
        dashboard.confirmModal();
    }

    @Then("el usuario accede al home banking como {string}")
    public void isLoggedInAs(String name) {
        expect.text(dashboard.userName(), name);
    }

    @Then("se muestra el error de login {string}")
    public void loginErrorIsShown(String message) {
        expect.containsText(login.error(), message);
    }

    @Then("se muestra la página de login")
    public void loginPageIsShown() {
        expect.hasClass(login.view(), "active");
    }
}
