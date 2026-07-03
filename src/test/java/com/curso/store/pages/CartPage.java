package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class CartPage extends PageObject {

    private static final By CART_TITLE = By.cssSelector("[data-test='cart-title']");
    private static final By CHECKOUT_BUTTON = By.cssSelector("[data-test='btn-checkout']");
    private static final By CART_TOTAL = By.cssSelector("[data-test='cart-total']");
    private static final By CART_SUBTOTAL = By.cssSelector("[data-test='cart-subtotal']");

    private By cartItemByName(String productName) {
        return By.xpath(
                "//*[@data-test='cart-item']" +
                "[.//*[@data-test='cart-item-name' and normalize-space()='" + productName + "']]"
        );
    }

    private By cartItemQuantityByName(String productName) {
        return By.xpath(
                "//*[@data-test='cart-item']" +
                "[.//*[@data-test='cart-item-name' and normalize-space()='" + productName + "']]" +
                "//*[@data-test='input-qty']"
        );
    }

    @Step("Verificar que el carrito esta visible")
    public boolean isDisplayed() {
        return $(CART_TITLE).isVisible();
    }

    @Step("Verificar que el producto esta en el carrito")
    public boolean hasProduct(String productName) {
        return $(cartItemByName(productName)).isVisible();
    }

    @Step("Leer la cantidad del producto en el carrito")
    public String quantityOf(String productName) {
        // El input del carrito es readonly y guarda el valor en el atributo 'value'.
        String value = $(cartItemQuantityByName(productName)).getAttribute("value");
        return value == null ? "" : value.trim();
    }

    @Step("Leer el total del carrito")
    public String total() {
        return $(CART_TOTAL).getText();
    }

    @Step("Leer el subtotal del carrito")
    public String subtotal() {
        return $(CART_SUBTOTAL).getText();
    }

    @Step("Ir al checkout")
    public void proceedToCheckout() {
        $(CHECKOUT_BUTTON).click();
    }
}
