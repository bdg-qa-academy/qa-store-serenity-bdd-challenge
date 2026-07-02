package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ProductDetailPage extends PageObject {

    private static final By PRODUCT_DETAIL = By.cssSelector("[data-test='product-detail']");
    private static final By DETAIL_NAME = By.cssSelector("[data-test='detail-name']");
    private static final By QUANTITY_INPUT = By.cssSelector("[data-test='input-quantity']");
    private static final By QUANTITY_PLUS_BUTTON = By.cssSelector("[data-test='btn-qty-plus']");
    private static final By ADD_TO_CART_BUTTON = By.cssSelector("[data-test='btn-add-to-cart']");

    @Step("Verificar que el detalle del producto esta visible")
    public boolean isDisplayed() {
        return $(PRODUCT_DETAIL).isVisible();
    }

    @Step("Leer nombre en detalle de producto")
    public String productName() {
        return $(DETAIL_NAME).getText();
    }

    @Step("Seleccionar cantidad del producto")
    public void selectQuantity(int quantity) {
        while (Integer.parseInt($(QUANTITY_INPUT).getValue()) < quantity) {
            $(QUANTITY_PLUS_BUTTON).click();
        }
    }

    @Step("Agregar producto al carrito desde detalle")
    public void addToCart() {
        $(ADD_TO_CART_BUTTON).click();
    }
}
