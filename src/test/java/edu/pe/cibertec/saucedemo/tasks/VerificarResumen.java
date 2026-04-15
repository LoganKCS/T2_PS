package edu.pe.cibertec.saucedemo.tasks;

import com.microsoft.playwright.Page;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import static org.assertj.core.api.Assertions.assertThat;

public class VerificarResumen {
    public static Performable montoTotal(String expectedTotal) {
        return Task.where("{0} verifies item total", actor -> {
            Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
            String text = page.locator(CheckoutPage.SUBTOTAL_LABEL).textContent();
            assertThat(text).contains(expectedTotal);
        });
    }
}
