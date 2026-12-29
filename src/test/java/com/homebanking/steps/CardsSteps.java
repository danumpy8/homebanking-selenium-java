package com.homebanking.steps;

import com.homebanking.pages.CardsPage;
import com.homebanking.support.Expect;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CardsSteps {

    private final CardsPage cards;
    private final Expect expect;

    public CardsSteps(CardsPage cards, Expect expect) {
        this.cards = cards;
        this.expect = expect;
    }

    @When("el usuario genera una tarjeta virtual para {string}")
    public void generate(String account) {
        int before = cards.cardsCount();
        cards.selectAccount(account);
        cards.generate();
        expect.count(cards.cards(), before + 1);
    }

    @When("el usuario elimina la primera tarjeta")
    public void deleteFirst() {
        cards.deleteFirstCard();
    }

    @Then("se muestra una tarjeta vinculada a {string}")
    public void cardLinkedTo(String accountSuffix) {
        expect.count(cards.cards(), 1);
        expect.containsText(cards.cardStatus(), accountSuffix);
    }

    @Then("se listan {int} tarjetas virtuales")
    public void cardsCount(int count) {
        expect.count(cards.cards(), count);
    }

    @Then("no hay tarjetas virtuales")
    public void noCards() {
        expect.containsText(cards.emptyState(), "No tienes una tarjeta virtual activa");
    }

    @Then("no se permite generar otra tarjeta")
    public void cannotGenerate() {
        expect.hidden(cards.generateButton());
    }
}
