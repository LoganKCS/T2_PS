package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.interactions.Enter;

public class CompletarCheckout {
    public static Performable conDatos(String nombre, String apellido, String zip) {
        return Task.where("{0} completes checkout info",
            Click.on(CarritoPage.BOTON_CARRITO),
            Click.on(CheckoutPage.BTN_CHECKOUT),
            Enter.theValue(nombre).into(CheckoutPage.FIRST_NAME_INP),
            Enter.theValue(apellido).into(CheckoutPage.LAST_NAME_INP),
            Enter.theValue(zip).into(CheckoutPage.POSTAL_CODE_INP),
            Click.on(CheckoutPage.BTN_CONTINUE)
        );
    }
}
