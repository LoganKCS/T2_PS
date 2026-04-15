package edu.pe.cibertec.saucedemo.tasks;

import com.microsoft.playwright.Page;
import edu.pe.cibertec.saucedemo.ui.ProductosPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import static org.assertj.core.api.Assertions.assertThat;

public class VerificarDetalle {

    public static Performable precioPrimerProducto(String expectedPrice) {
        return Task.where("{0} verifies first product price", actor -> {
            Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
            String price = page.locator(ProductosPage.FIRST_ITEM_PRICE).textContent();
            assertThat(price).isEqualTo(expectedPrice);
        });
    }

    public static Performable precioUltimoProducto(String expectedPrice) {
        return Task.where("{0} verifies last product price", actor -> {
            Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
            String price = page.locator(ProductosPage.LAST_ITEM_PRICE).textContent();
            assertThat(price).isEqualTo(expectedPrice);
        });
    }

    public static Performable nombre(String expectedName) {
        return Task.where("{0} verifies product name", actor -> {
            Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
            String name = page.locator(ProductosPage.PRODUCT_NAME).textContent();
            assertThat(name).isEqualTo(expectedName);
        });
    }

    public static Performable precio(String expectedPrice) {
        return Task.where("{0} verifies product price", actor -> {
            Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
            String price = page.locator(ProductosPage.PRODUCT_PRICE).textContent();
            assertThat(price).isEqualTo(expectedPrice);
        });
    }

    public static Performable botonAgregar() {
        return Task.where("{0} verifies add button is visible", actor -> {
            Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
            boolean visible = page.locator(ProductosPage.ADD_TO_CART_BUTTON).isVisible();
            assertThat(visible).isTrue();
        });
    }
}
