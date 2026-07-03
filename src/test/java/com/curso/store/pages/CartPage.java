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
                "[.//*[@data-test='cart-item-name' and normalize-space()=" + xpathLiteral(productName) + "]]"
        );
    }

    private By cartItemQuantityByName(String productName) {
        return By.xpath(
                "//*[@data-test='cart-item']" +
                "[.//*[@data-test='cart-item-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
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

    @Step("Leer cantidad del producto en el carrito")
    public int quantityOf(String productName) {
        return Integer.parseInt($(cartItemQuantityByName(productName)).getAttribute("value"));
    }

    @Step("Leer subtotal del carrito")
    public String subtotal() {
        return $(CART_SUBTOTAL).getText();
    }

    @Step("Leer el total del carrito")
    public String total() {
        return $(CART_TOTAL).getText();
    }

    @Step("Ir al checkout")
    public void proceedToCheckout() {
        $(CHECKOUT_BUTTON).click();
    }

    private String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }

        String[] parts = value.split("'");
        StringBuilder expression = new StringBuilder("concat(");
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                expression.append(", \"'\", ");
            }
            expression.append("'").append(parts[i]).append("'");
        }
        return expression.append(")").toString();
    }
}
