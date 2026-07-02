package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ProductDetailPage extends PageObject {

    private static final By PRODUCT_DETAIL = By.cssSelector("[data-test='product-detail']");
    private static final By PRODUCT_NAME = By.cssSelector("[data-test='detail-name']");
    private static final By QUANTITY_INPUT = By.cssSelector("[data-test='input-quantity']");
    private static final By QUANTITY_PLUS = By.cssSelector("[data-test='btn-qty-plus']");
    private static final By QUANTITY_MINUS = By.cssSelector("[data-test='btn-qty-minus']");
    private static final By ADD_TO_CART = By.cssSelector("[data-test='btn-add-to-cart']");
    private static final By ADD_TO_WISHLIST = By.cssSelector("[data-test='btn-wishlist']");

    @Step("Verificar que la pagina de detalle del producto esta visible")
    public boolean isDisplayed() {
        return $(PRODUCT_DETAIL).isVisible();
    }

    @Step("Leer el nombre del producto en detalle")
    public String productName() {
        return $(PRODUCT_NAME).getText();
    }

    @Step("Establecer la cantidad del producto")
    public void setQuantity(int quantity) {
        int current = Integer.parseInt($(QUANTITY_INPUT).getValue());
        while (current < quantity) {
            $(QUANTITY_PLUS).click();
            current++;
        }
        while (current > quantity) {
            $(QUANTITY_MINUS).click();
            current--;
        }
    }

    @Step("Agregar el producto al carrito")
    public void addToCart() {
        $(ADD_TO_CART).click();
    }

    @Step("Agregar el producto a favoritos")
    public void addToWishlist() {
        $(ADD_TO_WISHLIST).click();
    }
}
