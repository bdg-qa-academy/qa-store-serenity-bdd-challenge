package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class WishlistPage extends PageObject {

    private static final By WISHLIST_TITLE = By.cssSelector("[data-test='wishlist-title']");
    private static final By WISHLIST_GRID = By.cssSelector("[data-test='wishlist-grid']");

    private By wishlistItemByName(String productName) {
        // Los items del wishlist se renderizan con UI.productCard(), por eso comparten
        // los mismos data-test que el catalogo (product-card / product-name).
        return By.xpath(
                "//*[@data-test='wishlist-grid']" +
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()='" + productName + "']]"
        );
    }

    @Step("Verificar que la lista de favoritos esta visible")
    public boolean isDisplayed() {
        return $(WISHLIST_TITLE).isVisible() && $(WISHLIST_GRID).isVisible();
    }

    @Step("Verificar que el producto esta en favoritos")
    public boolean hasProduct(String productName) {
        return $(wishlistItemByName(productName)).isVisible();
    }
}
