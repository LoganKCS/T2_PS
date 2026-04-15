package edu.pe.cibertec.saucedemo.stepdefinitions;

import com.microsoft.playwright.Page;
import edu.pe.cibertec.saucedemo.tasks.CompletarCheckout;
import edu.pe.cibertec.saucedemo.tasks.VerificarResumen;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import net.serenitybdd.screenplay.playwright.interactions.Click;

import static org.assertj.core.api.Assertions.assertThat;

public class CheckoutStepDefinitions {

    @And("she proceeds to checkout with first name {string}, last name {string} and postal code {string}")
    public void sheProceedsToCheckout(String firstName, String lastName, String zip) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompletarCheckout.conDatos(firstName, lastName, zip)
        );
    }

    @And("she verifies the order summary shows item total {string}")
    public void sheVerifiesTheOrderSummary(String total) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarResumen.montoTotal(total)
        );
    }

    @And("she completes the order")
    public void sheCompletesTheOrder() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CheckoutPage.BTN_FINISH)
        );
    }

    @Then("she should see the confirmation message {string}")
    public void sheShouldSeeTheConfirmation(String message) {
        Actor actor = OnStage.theActorInTheSpotlight();
        Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
        String confirmText = page.locator(CheckoutPage.COMPLETE_HEADER).textContent();
        assertThat(confirmText).isEqualTo(message);
    }

    @Then("the checkout error message should contain {string}")
    public void theCheckoutErrorMessageShouldContain(String error) {
        Actor actor = OnStage.theActorInTheSpotlight();
        Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
        String errorText = page.locator(CheckoutPage.ERROR_MESSAGE).textContent();
        assertThat(errorText).contains(error);
    }

    @And("the checkout form should remain visible")
    public void theCheckoutFormRemainsVisible() {
        Actor actor = OnStage.theActorInTheSpotlight();
        Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
        boolean visible = page.locator(CheckoutPage.BTN_CONTINUE).isVisible();
        assertThat(visible).isTrue();
    }
}
