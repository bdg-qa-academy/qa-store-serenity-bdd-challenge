package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;

import java.text.Normalizer;
import java.util.Locale;

public class CatalogPage extends PageObject {

    private static final By PRODUCT_GRID = By.cssSelector("[data-test='product-grid']");
    private static final By USER_NAME = By.cssSelector("[data-test='user-name']");
    private static final By SEARCH_INPUT = By.cssSelector("[data-test='input-search']");
    private static final By RESULTS_COUNT = By.cssSelector("[data-test='results-count']");
    private static final By PRODUCT_CARDS = By.cssSelector("[data-test='product-card']");
    private static final By PRICE_MIN = By.cssSelector("[data-test='input-price-min']");
    private static final By PRICE_MAX = By.cssSelector("[data-test='input-price-max']");
    private static final By APPLY_FILTERS = By.cssSelector("[data-test='btn-apply-filters']");
    private static final By SORT_SELECT = By.cssSelector("[data-test='select-sort']");
    private static final By WISHLIST_NAVIGATION = By.cssSelector("[data-test='nav-wishlist']");

    private By productCardByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]"
        );
    }

    private By productPriceByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//*[@data-test='product-price']/*[contains(@class,'price-current')]"
        );
    }

    private By addToCartButtonByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//*[@data-test='btn-add-to-cart']"
        );
    }

    private By wishlistButtonByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//*[@data-test='btn-wishlist-toggle']"
        );
    }

    private By productNameLink(String productName) {
        return By.xpath(
                "//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]"
        );
    }

    @Step("Verificar que el catalogo esta visible")
    public boolean isDisplayed() {
        return $(PRODUCT_GRID).isVisible();
    }

    @Step("Leer el nombre del usuario visible en el header")
    public String visibleUserName() {
        return $(USER_NAME).getText();
    }

    @Step("Buscar producto por nombre")
    public void searchFor(String productName) {
        $(SEARCH_INPUT).clear();
        $(SEARCH_INPUT).type(productName);
        $(SEARCH_INPUT).sendKeys(Keys.ENTER);
    }

    @Step("Filtrar el catalogo por la categoria {0}")
    public void filterByCategory(String category) {
        String categorySlug = Normalizer.normalize(category, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");

        $(By.cssSelector("[data-test='checkbox-cat-" + categorySlug + "']")).click();
    }

    @Step("Definir rango de precio entre {0} y {1}")
    public void setPriceRange(String minimum, String maximum) {
        $(PRICE_MIN).clear();
        $(PRICE_MIN).type(minimum);
        $(PRICE_MAX).clear();
        $(PRICE_MAX).type(maximum);

        var applyButton = $(APPLY_FILTERS);
        ((JavascriptExecutor) getDriver()).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                applyButton
        );
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", applyButton);
    }

    @Step("Ordenar productos por precio de mayor a menor")
    public void sortByPriceDescending() {
        $(SORT_SELECT).selectByValue("price-desc");
    }

    @Step("Leer el resumen de resultados")
    public String resultsSummary() {
        return $(RESULTS_COUNT).getText();
    }

    @Step("Contar las tarjetas visibles")
    public int visibleProductCount() {
        return findAll(PRODUCT_CARDS).size();
    }

    @Step("Leer el nombre del primer producto visible")
    public String firstVisibleProductName() {
        return findAll(By.cssSelector("[data-test='product-name']")).get(0).getText();
    }

    @Step("Verificar que el producto buscado esta visible")
    public boolean isProductVisible(String productName) {
        return $(productCardByName(productName)).isVisible();
    }

    @Step("Leer el precio del producto buscado")
    public String priceOf(String productName) {
        return $(productPriceByName(productName)).getText();
    }

    @Step("Agregar el producto visible al carrito")
    public void addProductToCart(String productName) {
        $(addToCartButtonByName(productName)).click();
    }

    @Step("Agregar {0} a favoritos")
    public void addProductToWishlist(String productName) {
        $(wishlistButtonByName(productName)).click();
    }

    @Step("Abrir la lista de favoritos")
    public void openWishlist() {
        $(WISHLIST_NAVIGATION).click();
    }

    @Step("Abrir el detalle de {0}")
    public void openProductDetail(String productName) {
        $(productNameLink(productName)).click();
    }

    @Step("Abrir el carrito desde el encabezado")
    public void openCart() {
        $("[data-test='nav-cart']").click();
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
