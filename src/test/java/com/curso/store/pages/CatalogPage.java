package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class CatalogPage extends PageObject {

    private static final By PRODUCT_GRID = By.cssSelector("[data-test='product-grid']");
    private static final By USER_NAME = By.cssSelector("[data-test='user-name']");
    private static final By SEARCH_INPUT = By.cssSelector("[data-test='input-search']");
    private static final By PRICE_MIN_INPUT = By.cssSelector("[data-test='input-price-min']");
    private static final By PRICE_MAX_INPUT = By.cssSelector("[data-test='input-price-max']");
    private static final By APPLY_FILTERS_BUTTON = By.cssSelector("[data-test='btn-apply-filters']");
    private static final By SORT_SELECT = By.cssSelector("[data-test='select-sort']");
    private static final By RESULTS_COUNT = By.cssSelector("[data-test='results-count']");
    private static final By PRODUCT_CARDS = By.cssSelector("[data-test='product-card']");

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

    private By productLinkByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//*[@data-test='product-name']"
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

    @Step("Filtrar productos por categoria")
    public void filterByCategory(String categoryName) {
        $(categoryCheckbox(categoryName)).click();
        applyFilters();
    }

    @Step("Definir rango de precio")
    public void definePriceRange(String minPrice, String maxPrice) {
        $(PRICE_MIN_INPUT).clear();
        $(PRICE_MIN_INPUT).type(minPrice);
        $(PRICE_MAX_INPUT).clear();
        $(PRICE_MAX_INPUT).type(maxPrice);
        applyFilters();
    }

    @Step("Ordenar productos por precio de mayor a menor")
    public void sortByPriceDescending() {
        new Select(find(SORT_SELECT)).selectByValue("price-desc");
    }

    @Step("Leer el resumen de resultados")
    public String resultsSummary() {
        return $(RESULTS_COUNT).getText();
    }

    @Step("Contar las tarjetas visibles")
    public int visibleProductCount() {
        return findAll(PRODUCT_CARDS).size();
    }

    @Step("Verificar que el producto buscado esta visible")
    public boolean isProductVisible(String productName) {
        return $(productCardByName(productName)).isVisible();
    }

    @Step("Leer el precio del producto buscado")
    public String priceOf(String productName) {
        return $(productPriceByName(productName)).getText();
    }

    @Step("Leer el primer producto visible")
    public String firstVisibleProductName() {
        return findAll(PRODUCT_CARDS).get(0).find(By.cssSelector("[data-test='product-name']")).getText();
    }

    @Step("Agregar el producto visible al carrito")
    public void addProductToCart(String productName) {
        $(addToCartButtonByName(productName)).click();
    }

    @Step("Agregar producto a favoritos desde catalogo")
    public void addProductToWishlist(String productName) {
        $(wishlistButtonByName(productName)).click();
    }

    @Step("Abrir detalle del producto desde catalogo")
    public void openProductDetail(String productName) {
        $(productLinkByName(productName)).click();
    }

    @Step("Abrir el carrito desde el encabezado")
    public void openCart() {
        $("[data-test='nav-cart']").click();
    }

    @Step("Abrir favoritos desde el encabezado")
    public void openWishlist() {
        $("[data-test='nav-wishlist']").click();
    }

    private By categoryCheckbox(String categoryName) {
        String categoryId = categoryName.toLowerCase()
                .replace("á", "a")
                .replace("é", "e")
                .replace("í", "i")
                .replace("ó", "o")
                .replace("ú", "u");
        return By.cssSelector("[data-test='checkbox-cat-" + categoryId + "']");
    }

    private void applyFilters() {
        WebElement button = find(APPLY_FILTERS_BUTTON);
        ((JavascriptExecutor) getDriver()).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                button
        );
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", button);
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
