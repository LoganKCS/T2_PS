package edu.pe.cibertec.saucedemo.ui;

public class CarritoPage {
    public static final String BOTON_CARRITO = ".shopping_cart_link";
    public static final String BADGE_CARRITO = ".shopping_cart_badge";
    public static final String ITEMS_EN_CARRITO = "[data-test='inventory-item-name']";

    public static String botonProducto(String productName) {
        return "//div[contains(@class,'inventory_item_name') and text()='" + productName + "']/ancestor::div[contains(@class,'item')]//button";
    }
}
