package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ProductDetailPage extends PageObject {

    private static final By PRODUCT_DETAIL_PAGE = By.cssSelector("[data-test='product-detail-page']");
    private static final By DETAIL_NAME = By.cssSelector("[data-test='detail-name']");
    private static final By QUANTITY_INPUT = By.cssSelector("[data-test='input-quantity']");
    private static final By QUANTITY_MINUS = By.cssSelector("[data-test='btn-qty-minus']");
    private static final By QUANTITY_PLUS = By.cssSelector("[data-test='btn-qty-plus']");
    private static final By ADD_TO_CART = By.cssSelector("[data-test='btn-add-to-cart']");
    private static final By CART_NAV = By.cssSelector("[data-test='nav-cart']");

    @Step("Verificar que el detalle de producto esta visible")
    public boolean isDisplayed() {
        return $(PRODUCT_DETAIL_PAGE).isVisible();
    }

    @Step("Leer nombre del producto en detalle")
    public String productName() {
        return $(DETAIL_NAME).getText();
    }

    @Step("Seleccionar unidades del producto")
    public void selectQuantity(int desiredQuantity) {
        int currentQuantity = currentQuantity();
        while (currentQuantity < desiredQuantity) {
            $(QUANTITY_PLUS).click();
            currentQuantity++;
        }
        while (currentQuantity > desiredQuantity) {
            $(QUANTITY_MINUS).click();
            currentQuantity--;
        }
    }

    @Step("Agregar producto al carrito desde detalle")
    public void addToCart() {
        $(ADD_TO_CART).click();
    }

    @Step("Abrir carrito desde detalle")
    public void openCart() {
        $(CART_NAV).click();
    }

    private int currentQuantity() {
        return Integer.parseInt($(QUANTITY_INPUT).getAttribute("value"));
    }
}
