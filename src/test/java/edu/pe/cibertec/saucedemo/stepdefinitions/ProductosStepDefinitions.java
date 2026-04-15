package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.OrdenarProductos;
import edu.pe.cibertec.saucedemo.tasks.VerificarDetalle;
import edu.pe.cibertec.saucedemo.tasks.ClickOnProduct;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

public class ProductosStepDefinitions {

    @And("she sorts the products by {string}")
    public void sheSortsTheProductsBy(String sortOption) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                OrdenarProductos.por(sortOption)
        );
    }

    @Then("the first product should have price {string}")
    public void theFirstProductShouldHavePrice(String price) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarDetalle.precioPrimerProducto(price)
        );
    }

    @And("the last product should have price {string}")
    public void theLastProductShouldHavePrice(String price) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarDetalle.precioUltimoProducto(price)
        );
    }

    @And("she clicks on the product {string}")
    public void sheClicksOnTheProduct(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ClickOnProduct.named(productName)
        );
    }

    @Then("she should see the product name {string}")
    public void sheShouldSeeTheProductName(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarDetalle.nombre(productName)
        );
    }

    @And("she should see the product price {string}")
    public void sheShouldSeeTheProductPrice(String productPrice) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarDetalle.precio(productPrice)
        );
    }

    @And("she should see the Add to cart button")
    public void heShouldSeeTheAddToCartButton() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarDetalle.botonAgregar()
        );
    }

}
