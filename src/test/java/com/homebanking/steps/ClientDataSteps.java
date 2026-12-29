package com.homebanking.steps;

import com.homebanking.pages.ClientDataPage;
import com.homebanking.support.Expect;
import io.cucumber.java.en.Then;

import java.util.Map;

public class ClientDataSteps {

    private static final Map<String, String> FIELDS = Map.of(
            "Nombre", "name",
            "DNI", "dni",
            "Email", "email",
            "Teléfono", "phone",
            "Dirección", "address");

    private final ClientDataPage clientData;
    private final Expect expect;

    public ClientDataSteps(ClientDataPage clientData, Expect expect) {
        this.clientData = clientData;
        this.expect = expect;
    }

    @Then("se muestran los datos personales:")
    public void personalData(Map<String, String> expected) {
        expected.forEach((label, value) -> expect.text(clientData.field(FIELDS.get(label)), value));
    }

    @Then("se listan {int} cuentas y {int} tarjetas")
    public void productsCount(int accounts, int cards) {
        expect.count(clientData.accounts(), accounts);
        expect.count(clientData.cards(), cards);
    }
}
