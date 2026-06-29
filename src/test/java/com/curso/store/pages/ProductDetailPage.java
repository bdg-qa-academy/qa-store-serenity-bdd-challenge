package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class ProductDetailPage extends PageObject {

    private static final By PRODUCT_DETAIL = By.cssSelector("[data-test='product-detail']");
    private static final By DETAIL_NAME = By.cssSelector("[data-test='detail-name']");
    private static final By QUANTITY_INPUT = By.cssSelector("[data-test='input-quantity']");
    private static final By BTN_QTY_MINUS = By.cssSelector("[data-test='btn-qty-minus']");
    private static final By BTN_QTY_PLUS = By.cssSelector("[data-test='btn-qty-plus']");
    private static final By BTN_ADD_TO_CART = By.cssSelector("[data-test='btn-add-to-cart']");
    private static final By NAV_CART = By.cssSelector("[data-test='nav-cart']");

    @Step("Verificar que el detalle del producto esta visible")
    public boolean isDisplayed() {
        return $(PRODUCT_DETAIL).isVisible();
    }

    @Step("Leer el nombre del producto en el detalle")
    public String productName() {
        return $(DETAIL_NAME).getText();
    }

    @Step("Definir la cantidad de unidades del producto")
    public void setQuantity(int targetQuantity) {
        int currentQuantity = Integer.parseInt($(QUANTITY_INPUT).getAttribute("value"));
        int delta = targetQuantity - currentQuantity;

        for (int i = 0; i < delta; i++) {
            $(BTN_QTY_PLUS).click();
        }
        for (int i = 0; i < -delta; i++) {
            $(BTN_QTY_MINUS).click();
        }
    }

    @Step("Agregar el producto al carrito desde el detalle")
    public void addToCart() {
        $(BTN_ADD_TO_CART).click();
    }

    @Step("Abrir el carrito desde el encabezado")
    public void openCart() {
        $(NAV_CART).click();
    }
}
