package com.homebanking.steps;

import com.homebanking.pages.ServicesPage;
import com.homebanking.support.Expect;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class ServicesSteps {

    private final ServicesPage services;
    private final Expect expect;

    public ServicesSteps(ServicesPage services, Expect expect) {
        this.services = services;
        this.expect = expect;
    }

    @When("el usuario selecciona el servicio {string}")
    public void selectService(String service) {
        services.selectService(service);
    }

    @When("el usuario paga el servicio {string} desde {string}")
    public void pay(String service, String account) {
        services.selectService(service);
        services.selectAccount(account);
        services.submit();
    }

    @When("el usuario paga el servicio {string} desde {string} por {string}")
    public void payAmount(String service, String account, String amount) {
        services.selectService(service);
        services.fillAmount(amount);
        services.selectAccount(account);
        services.submit();
    }

    @Then("se muestra el detalle del servicio {string} de {string} con monto sugerido {string}")
    public void serviceDetail(String service, String company, String amount) {
        expect.visible(services.details());
        expect.text(services.serviceName(), service);
        expect.text(services.company(), company);
        expect.value(services.amount(), amount);
    }

    @Then("se muestra la confirmación del pago")
    public void paymentConfirmed() {
        expect.containsText(services.success(), "¡Pago Finalizado con éxito!");
    }

    @Then("el usuario puede descargar el comprobante {string}")
    public void downloadReceipt(String filePrefix) {
        assertThat(services.downloadReceipt()).startsWith(filePrefix).endsWith(".pdf");
    }

    @Then("se muestra el error de pago {string}")
    public void errorIsShown(String message) {
        // El sitio nunca hace visible #service-error y Selenium solo lee texto visible: se comprueba el toast
        expect.containsText(services.toast(), message);
    }
}
