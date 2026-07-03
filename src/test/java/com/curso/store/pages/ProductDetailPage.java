package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ProductDetailPage extends PageObject {

    private static final By DETAIL_PAGE = By.cssSelector("[data-test='product-detail-page']");
    private static final By DETAIL_NAME = By.cssSelector("[data-test='detail-name']");
    private static final By DETAIL_PRICE = By.cssSelector("[data-test='detail-price']");
    private static final By INPUT_QUANTITY = By.cssSelector("[data-test='input-quantity']");
    private static final By BTN_QTY_PLUS = By.cssSelector("[data-test='btn-qty-plus']");
    private static final By BTN_QTY_MINUS = By.cssSelector("[data-test='btn-qty-minus']");
    private static final By BTN_ADD_TO_CART = By.cssSelector("[data-test='btn-add-to-cart']");

    @Step("Verificar que la pagina de detalle esta visible")
    public boolean isDisplayed() {
        return $(DETAIL_PAGE).isVisible();
    }

    @Step("Leer el nombre del producto en el detalle")
    public String productName() {
        return $(DETAIL_NAME).getText();
    }

    @Step("Leer el precio del producto en el detalle")
    public String price() {
        return $(DETAIL_PRICE).getText();
    }

    @Step("Leer la cantidad seleccionada actualmente")
    public int currentQuantity() {
        String value = $(INPUT_QUANTITY).getDomProperty("value");
        return Integer.parseInt(value);
    }

    @Step("Seleccionar la cantidad deseada del producto")
    public void selectQuantity(int desired) {
        if (desired < 1) {
            throw new IllegalArgumentException("La cantidad minima es 1");
        }

        int current = currentQuantity();
        int diff = desired - current;

        while (diff > 0) {
            $(BTN_QTY_PLUS).click();
            diff--;
        }
        while (diff < 0) {
            $(BTN_QTY_MINUS).click();
            diff++;
        }
    }

    @Step("Agregar el producto al carrito desde el detalle")
    public void addToCart() {
        $(BTN_ADD_TO_CART).click();
    }
}
