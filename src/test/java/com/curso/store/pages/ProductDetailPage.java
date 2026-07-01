package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ProductDetailPage extends PageObject {

    private static final By PRODUCT_DETAIL_PAGE = By.cssSelector("[data-test='product-detail-page']");
    private static final By DETAIL_NAME = By.cssSelector("[data-test='detail-name']");
    private static final By QTY_PLUS = By.cssSelector("[data-test='btn-qty-plus']");
    private static final By INPUT_QUANTITY = By.cssSelector("[data-test='input-quantity']");
    private static final By ADD_TO_CART = By.cssSelector("[data-test='btn-add-to-cart']");
    private static final By NAV_CART = By.cssSelector("[data-test='nav-cart']");

    @Step("Verificar que el detalle del producto esta visible")
    public boolean isDisplayed() {
        return $(PRODUCT_DETAIL_PAGE).isVisible();
    }

    @Step("Leer nombre del producto en el detalle")
    public String productName() {
        return $(DETAIL_NAME).getText();
    }

    @Step("Seleccionar {0} unidades en el detalle del producto")
    public void setQuantity(int quantity) {
        for (int i = 1; i < quantity; i++) {
            $(QTY_PLUS).click();
        }
    }

    @Step("Agregar al carrito desde el detalle del producto")
    public void addToCart() {
        $(ADD_TO_CART).click();
    }

    @Step("Abrir el carrito desde el encabezado")
    public void openCart() {
        $(NAV_CART).click();
    }
}
