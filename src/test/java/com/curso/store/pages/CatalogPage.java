package com.curso.store.pages;
 
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
 
public class CatalogPage extends PageObject {
 
    private static final By PRODUCT_GRID = By.cssSelector("[data-test='product-grid']");
    private static final By USER_NAME = By.cssSelector("[data-test='user-name']");
    private static final By SEARCH_INPUT = By.cssSelector("[data-test='input-search']");
    private static final By RESULTS_COUNT = By.cssSelector("[data-test='results-count']");
    private static final By PRODUCT_CARDS = By.cssSelector("[data-test='product-card']");
    private static final By PRODUCT_NAME_IN_CARD = By.cssSelector("[data-test='product-name']");
    private static final By PRICE_MIN = By.cssSelector("[data-test='input-price-min']");
    private static final By PRICE_MAX = By.cssSelector("[data-test='input-price-max']");
    private static final By APPLY_FILTERS = By.cssSelector("[data-test='btn-apply-filters']");
    private static final By SORT_SELECT = By.cssSelector("[data-test='select-sort']");
    private static final By NAV_WISHLIST = By.cssSelector("[data-test='nav-wishlist']");
 
    private By categoryCheckboxByLabel(String categoryName) {
        return By.xpath(
                "//label[starts-with(@data-test,'filter-cat-')]" +
                "[contains(normalize-space(.), " + xpathLiteral(categoryName) + ")]" +
                "//input[@type='checkbox']"
        );
    }
 
    private By wishlistToggleByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//button[@data-test='btn-wishlist-toggle']"
        );
    }
 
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
 
    @Step("Filtrar el catalogo por categoria")
    public void filterByCategory(String categoryName) {
        $(categoryCheckboxByLabel(categoryName)).click();
    }
 
    @Step("Definir el rango de precio del catalogo")
    public void setPriceRange(String minPrice, String maxPrice) {
        $(PRICE_MIN).type(minPrice);
        $(PRICE_MAX).type(maxPrice);
 
        var applyButton = $(APPLY_FILTERS);
        ((JavascriptExecutor) getDriver()).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                applyButton
        );
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", applyButton);
    }
 
    @Step("Ordenar los resultados del catalogo")
    public void sortBy(String visibleOptionText) {
        $(SORT_SELECT).selectByVisibleText(visibleOptionText);
    }
 
    @Step("Leer el nombre del primer producto visible")
    public String firstProductName() {
        return findAll(PRODUCT_CARDS).get(0).find(PRODUCT_NAME_IN_CARD).getText();
    }
 
    @Step("Agregar el producto visible a favoritos")
    public void addToWishlist(String productName) {
        $(wishlistToggleByName(productName)).click();
    }
 
    @Step("Abrir la lista de favoritos desde el encabezado")
    public void openWishlist() {
        $(NAV_WISHLIST).click();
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