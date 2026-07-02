package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class ProductDetailPage extends PageObject {

    private static final By PRODUCT_DETAIL = By.cssSelector("[data-test='product-detail']");
    private static final By QUANTITY_INPUT = By.cssSelector("[data-test='input-quantity']");
    private static final By QUANTITY_PLUS = By.cssSelector("[data-test='product-detail'] [data-test='btn-qty-plus']");
    private static final By QUANTITY_MINUS = By.cssSelector("[data-test='product-detail'] [data-test='btn-qty-minus']");
    private static final By ADD_TO_CART_BUTTON = By.cssSelector("[data-test='product-detail'] [data-test='btn-add-to-cart']");

    @Step("Verificar que el detalle del producto esta visible")
    public boolean isDisplayed() {
        return $(PRODUCT_DETAIL).isVisible();
    }

    @Step("Seleccionar cantidad del producto")
    public void selectQuantity(int quantity) {
        // El input es readonly: la cantidad solo se ajusta con los botones + / -.
        int current = readCurrentQuantity();
        int diff = quantity - current;
        By stepper = diff >= 0 ? QUANTITY_PLUS : QUANTITY_MINUS;
        int clicks = Math.abs(diff);
        for (int i = 0; i < clicks; i++) {
            $(stepper).click();
        }
    }

    private int readCurrentQuantity() {
        String value = $(QUANTITY_INPUT).getAttribute("value");
        try {
            return Integer.parseInt(value == null ? "1" : value.trim());
        } catch (NumberFormatException ex) {
            return 1;
        }
    }

    @Step("Agregar el producto al carrito desde el detalle")
    public void addToCart() {
        var button = $(ADD_TO_CART_BUTTON);
        ((JavascriptExecutor) getDriver()).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                button
        );
        button.click();
    }
}
