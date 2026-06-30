package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

public class CatalogPage extends PageObject {

    private static final By PRODUCT_GRID = By.cssSelector("[data-test='product-grid']");
    private static final By USER_NAME = By.cssSelector("[data-test='user-name']");
    private static final By SEARCH_INPUT = By.cssSelector("[data-test='input-search']");
    private static final By RESULTS_COUNT = By.cssSelector("[data-test='results-count']");
    private static final By PRODUCT_CARDS = By.cssSelector("[data-test='product-card']");
    private static final By PRICE_MIN = By.cssSelector("[data-test='input-price-min']");
    private static final By PRICE_MAX = By.cssSelector("[data-test='input-price-max']");
    private static final By APPLY_FILTERS = By.cssSelector("[data-test='btn-apply-filters']");
    private static final By CLEAR_FILTERS = By.cssSelector("[data-test='btn-clear-filters']");
    private static final By SORT_SELECT = By.cssSelector("[data-test='select-sort']");
    private static final By NAV_WISHLIST = By.cssSelector("[data-test='nav-wishlist']");
    private static final By PRODUCT_NAMES = By.cssSelector("[data-test='product-card'] [data-test='product-name']");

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

    private By categoryCheckboxById(String categoryId) {
        return By.cssSelector("[data-test='checkbox-cat-" + categoryId + "']");
    }

    private By wishlistToggleByProductName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//*[@data-test='btn-wishlist-toggle']"
        );
    }

    private By productNameLinkByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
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

    @Step("Agregar el producto visible al carrito")
    public void addProductToCart(String productName) {
        $(addToCartButtonByName(productName)).click();
    }

    @Step("Abrir el carrito desde el encabezado")
    public void openCart() {
        $("[data-test='nav-cart']").click();
    }

    @Step("Filtrar por la categoria {0}")
    public void filterByCategory(String categoryId) {
        var checkbox = $(categoryCheckboxById(categoryId));
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    @Step("Definir rango de precio entre {0} y {1}")
    public void setPriceRange(String min, String max) {
        $(PRICE_MIN).clear();
        $(PRICE_MIN).type(min);
        $(PRICE_MAX).clear();
        $(PRICE_MAX).type(max);
    }

    @Step("Aplicar filtros del catalogo")
    public void applyFilters() {
        $(APPLY_FILTERS).click();
    }

    @Step("Limpiar filtros del catalogo")
    public void clearFilters() {
        $(CLEAR_FILTERS).click();
    }

    @Step("Ordenar resultados por {0}")
    public void sortBy(String optionValue) {
        getDriver().findElement(SORT_SELECT);
        new org.openqa.selenium.support.ui.Select(
                getDriver().findElement(SORT_SELECT)
        ).selectByValue(optionValue);
    }

    @Step("Leer el primer producto visible en el catalogo")
    public String firstVisibleProductName() {
        return findAll(PRODUCT_NAMES).get(0).getText();
    }

    @Step("Marcar el producto como favorito desde el catalogo")
    public void addProductToWishlist(String productName) {
        $(wishlistToggleByProductName(productName)).click();
    }

    @Step("Abrir la lista de favoritos desde la navegacion")
    public void openWishlist() {
        $(NAV_WISHLIST).click();
    }

    @Step("Abrir el detalle del producto desde la tarjeta")
    public void openProductDetail(String productName) {
        var element = $(productNameLinkByName(productName));
        new Actions(getDriver()).scrollToElement(element.getWrappedElement()).perform();
        element.click();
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
