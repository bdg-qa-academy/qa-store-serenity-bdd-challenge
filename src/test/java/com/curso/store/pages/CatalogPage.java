package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import java.util.Map;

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
    private static final By WISHLIST_NAV = By.cssSelector("[data-test='nav-wishlist']");

    private By productCardByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]"
        );
    }

    private By productNameLinkByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//*[@data-test='product-name']"
        );
    }

    private By productPriceByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//*[@data-test='product-price']"
        );
    }

    private By addToCartButtonByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//*[@data-test='btn-add-to-cart']"
        );
    }

    private By wishlistToggleByName(String productName) {
        return By.xpath(
                "//div[@data-test='product-card']" +
                "[.//*[@data-test='product-name' and normalize-space()=" + xpathLiteral(productName) + "]]" +
                "//*[@data-test='btn-wishlist-toggle']"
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

    @Step("Filtrar productos por categoria")
    public void filterByCategory(String category) {
        $(By.cssSelector("[data-test='" + categoryFilterDataTest(category) + "']")).click();
    }

    @Step("Establecer el rango de precio")
    public void setPriceRange(String min, String max) {
        $(PRICE_MIN).clear();
        $(PRICE_MIN).type(min);
        $(PRICE_MAX).clear();
        $(PRICE_MAX).type(max);
    }

    @Step("Aplicar filtros en el catalogo")
    public void applyFilters() {
        $(APPLY_FILTERS).click();
    }

    @Step("Ordenar los productos")
    public void sortBy(String option) {
        String value = sortOptionValue(option);
        if (value != null) {
            $(SORT_SELECT).selectByValue(value);
        } else {
            $(SORT_SELECT).selectByVisibleText(option);
        }
    }

    @Step("Contar las tarjetas visibles")
    public int visibleProductCount() {
        return findAll(PRODUCT_CARDS).size();
    }

    @Step("Leer el resumen de resultados")
    public String resultsSummary() {
        return $(RESULTS_COUNT).getText();
    }

    @Step("Verificar que el producto buscado esta visible")
    public boolean isProductVisible(String productName) {
        return $(productCardByName(productName)).isVisible();
    }

    @Step("Agregar el producto a favoritos")
    public void addProductToWishlist(String productName) {
        $(wishlistToggleByName(productName)).click();
    }

    @Step("Abrir la lista de favoritos")
    public void openWishlist() {
        $(WISHLIST_NAV).click();
    }

    @Step("Abrir el detalle del producto")
    public void openProductDetail(String productName) {
        $(productNameLinkByName(productName)).click();
    }

    @Step("Agregar el producto visible al carrito")
    public void addProductToCart(String productName) {
        $(addToCartButtonByName(productName)).click();
    }

    @Step("Leer el precio del producto buscado")
    public String priceOf(String productName) {
        return $(productPriceByName(productName)).getText();
    }

    @Step("Buscar producto por nombre")
    public void searchFor(String productName) {
        $(SEARCH_INPUT).clear();
        $(SEARCH_INPUT).type(productName);
        $(SEARCH_INPUT).sendKeys(Keys.ENTER);
    }

    @Step("Abrir el carrito desde el encabezado")
    public void openCart() {
        $("[data-test='nav-cart']").click();
    }

    private String categoryFilterDataTest(String category) {
        String normalized = category.trim().toLowerCase();
        return switch (normalized) {
            case "auriculares", "auricular" -> "filter-cat-auriculares";
            case "laptops", "laptop", "portatiles", "portátil" -> "filter-cat-laptops";
            case "smartphones", "smartphone", "celulares", "celular" -> "filter-cat-smartphones";
            case "accesorios", "accesorio", "accessories" -> "filter-cat-accesorios";
            case "camaras", "camara", "cámara" -> "filter-cat-camaras";
            default -> "filter-cat-" + normalized;
        };
    }

    private String sortOptionValue(String option) {
        if (option == null) {
            return null;
        }

        return Map.of(
                "precio: mayor a menor", "price-desc",
                "precio: menor a mayor", "price-asc",
                "nombre: a - z", "name-asc",
                "nombre: z - a", "name-desc",
                "ordenar por: relevancia", "default",
                "mejor valorados", "rating-desc"
        ).get(option.trim().toLowerCase());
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
