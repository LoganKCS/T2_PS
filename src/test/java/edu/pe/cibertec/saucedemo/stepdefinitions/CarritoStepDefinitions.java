package edu.pe.cibertec.saucedemo.stepdefinitions;

import com.microsoft.playwright.Page;
import edu.pe.cibertec.saucedemo.tasks.AgregarAlCarrito;
import edu.pe.cibertec.saucedemo.tasks.EliminarDelCarrito;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import net.serenitybdd.screenplay.playwright.interactions.Click;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CarritoStepDefinitions {

    @And("she adds the product {string} to the cart")
    public void sheAddsTheProductToTheCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProducto(productName)
        );
    }

    @Then("the cart icon should display {string}")
    public void theCartIconShouldDisplay(String quantity) {
        Actor actor = OnStage.theActorInTheSpotlight();
        Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
        String counter = page.locator(CarritoPage.BADGE_CARRITO).textContent();
        assertThat(counter).isEqualTo(quantity);
    }

    @And("the cart should contain {string} and {string}")
    public void theCartShouldContainAnd(String product1, String product2) {
        Actor actor = OnStage.theActorInTheSpotlight();
        try {
            actor.attemptsTo(Click.on(CarritoPage.BOTON_CARRITO));
        } catch(Exception e) {}
        
        Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
        List<String> items = page.locator(CarritoPage.ITEMS_EN_CARRITO).allInnerTexts();
        assertThat(items).contains(product1, product2);
    }

    @And("she removes the product {string} from the cart")
    public void sheRemovesTheProductFromTheCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                EliminarDelCarrito.elProducto(productName)
        );
    }

    @And("the cart should only contain {string}")
    public void theCartShouldOnlyContain(String product1) {
        Actor actor = OnStage.theActorInTheSpotlight();
        try {
            actor.attemptsTo(Click.on(CarritoPage.BOTON_CARRITO));
        } catch(Exception e) {}
        
        Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
        List<String> items = page.locator(CarritoPage.ITEMS_EN_CARRITO).allInnerTexts();
        assertThat(items).containsExactly(product1);
    }
}
