package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class WishlistPage extends PageObject {

    private static final By WISHLIST_TITLE = By.cssSelector("[data-test='wishlist-title']");

    private By wishlistProductByName(String productName) {
        return By.xpath(
                "//*[@data-test='wishlist-grid']//*[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]"
        );
    }

    @Step("Verificar que favoritos esta visible")
    public boolean isDisplayed() {
        return $(WISHLIST_TITLE).isVisible();
    }

    @Step("Verificar producto en favoritos")
    public boolean hasProduct(String productName) {
        return $(wishlistProductByName(productName)).isVisible();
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
