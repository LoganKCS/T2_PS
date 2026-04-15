package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.ProductosPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.SelectFromOptions;

public class OrdenarProductos {
    public static Performable por(String criterio) {
        return Task.where("{0} sorts products by " + criterio,
            SelectFromOptions.byVisibleText(criterio).from(Target.the("dropdown").locatedBy(ProductosPage.ORDER_PRODUCT_SELECT))
        );
    }
}
