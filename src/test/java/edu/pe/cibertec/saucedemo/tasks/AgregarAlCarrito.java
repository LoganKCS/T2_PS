package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class AgregarAlCarrito {
    public static Performable elProducto(String productName) {
        return Task.where("{0} adds product to cart",
            Click.on(CarritoPage.botonProducto(productName))
        );
    }
}
