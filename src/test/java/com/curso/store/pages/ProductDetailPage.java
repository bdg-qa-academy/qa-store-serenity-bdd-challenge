package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ProductDetailPage extends PageObject {

    private static final By PRODUCT_DETAIL = By.cssSelector("[data-test='product-detail']");
    private static final By PRODUCT_NAME = By.cssSelector("[data-test='detail-name']");
    private static final By QUANTITY_INPUT = By.cssSelector("[data-test='input-quantity']");
    private static final By QUANTITY_PLUS = By.cssSelector("[data-test='btn-qty-plus']");
    private static final By ADD_TO_CART = By.cssSelector(
            "[data-test='product-detail'] [data-test='btn-add-to-cart']"
    );
    private static final By CART_NAVIGATION = By.cssSelector("[data-test='nav-cart']");

    @Step("Verificar que el detalle del producto esta visible")
    public boolean isDisplayed() {
        return $(PRODUCT_DETAIL).isVisible();
    }

    @Step("Leer el nombre del producto en detalle")
    public String productName() {
        return $(PRODUCT_NAME).getText();
    }

    @Step("Seleccionar {0} unidades del producto")
    public void selectQuantity(int quantity) {
        int currentQuantity = Integer.parseInt($(QUANTITY_INPUT).getValue());

        while (currentQuantity < quantity) {
            $(QUANTITY_PLUS).click();
            currentQuantity++;
        }
    }

    @Step("Leer la cantidad seleccionada")
    public int selectedQuantity() {
        return Integer.parseInt($(QUANTITY_INPUT).getValue());
    }

    @Step("Agregar el producto al carrito")
    public void addToCart() {
        $(ADD_TO_CART).click();
    }

    @Step("Abrir el carrito")
    public void openCart() {
        $(CART_NAVIGATION).click();
    }
}
