package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class WishlistPage extends PageObject {

    private static final By WISHLIST_CONTENT = By.cssSelector("[data-test='wishlist-content']");
    private static final By NAV_WISHLIST = By.cssSelector("[data-test='nav-wishlist']");

    private By productCardInWishlist(String productName) {
        return By.xpath(
                "//*[@data-test='wishlist-grid']" +
                "//*[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()='" + productName + "']]"
        );
    }

    private By productNameInWishlist(String productName) {
        return By.xpath(
                "//*[@data-test='wishlist-grid']" +
                "//*[@data-test='product-name' and normalize-space()='" + productName + "']"
        );
    }

    @Step("Abrir lista de favoritos desde el encabezado")
    public void openWishlist() {
        $(NAV_WISHLIST).click();
    }

    @Step("Verificar que la lista de favoritos esta visible")
    public boolean isDisplayed() {
        return $(WISHLIST_CONTENT).isVisible();
    }

    @Step("Verificar que el producto esta en favoritos")
    public boolean hasProduct(String productName) {
        return $(productCardInWishlist(productName)).isVisible();
    }

    @Step("Abrir detalle del producto desde favoritos")
    public void openProductDetail(String productName) {
        $(productNameInWishlist(productName)).click();
    }
}
