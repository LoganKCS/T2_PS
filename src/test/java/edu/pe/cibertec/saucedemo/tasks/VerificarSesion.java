package edu.pe.cibertec.saucedemo.tasks;

import com.microsoft.playwright.Page;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import static org.assertj.core.api.Assertions.assertThat;

public class VerificarSesion {

    public static Performable activa() {
        return Task.where("{0} verifies session is still active and products are visible", actor -> {
            Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
        
            boolean isCartVisible = page.locator(".shopping_cart_link").isVisible();
            assertThat(isCartVisible).isTrue();
            
            String titleText = page.locator(".title").textContent();
            assertThat(titleText).contains("Products");
        });
    }
}
