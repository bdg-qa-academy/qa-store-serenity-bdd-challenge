package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class WishlistPage extends PageObject {

    private static final By WISHLIST_TITLE = By.cssSelector("[data-test='wishlist-title']");
    private static final By WISHLIST_GRID = By.cssSelector("[data-test='wishlist-grid']");

    private By favoriteCardByName(String productName) {
        return By.xpath(
                "//*[@data-test='wishlist-grid']" +
                "//*[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()='" + productName + "']]"
        );
    }

    @Step("Verificar que la pagina de favoritos esta visible")
    public boolean isDisplayed() {
        return $(WISHLIST_TITLE).isVisible();
    }

    @Step("Verificar que el producto aparece en favoritos")
    public boolean hasProduct(String productName) {
        return $(WISHLIST_GRID).isVisible()
                && $(favoriteCardByName(productName)).isVisible();
    }
}
