package com.curso.store.pages;
 
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
 
public class WishlistPage extends PageObject {
 
    private static final By WISHLIST_TITLE = By.cssSelector("[data-test='wishlist-title']");
 
    private By productCardByName(String productName) {
        return By.xpath(
                "//*[@data-test='wishlist-grid']" +
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]"
        );
    }
 
    private By productNameLinkByName(String productName) {
        return By.xpath(
                "//*[@data-test='wishlist-grid']" +
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//*[@data-test='product-name']"
        );
    }
 
    @Step("Verificar que la lista de favoritos esta visible")
    public boolean isDisplayed() {
        return $(WISHLIST_TITLE).isVisible();
    }
 
    @Step("Verificar que el producto esta en favoritos")
    public boolean hasProduct(String productName) {
        return $(productCardByName(productName)).isVisible();
    }
 
    @Step("Abrir el detalle de un producto desde favoritos")
    public void openProductDetail(String productName) {
        $(productNameLinkByName(productName)).click();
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