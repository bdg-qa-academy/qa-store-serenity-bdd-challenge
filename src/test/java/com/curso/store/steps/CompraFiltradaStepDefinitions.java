package com.curso.store.steps;

import com.curso.store.pages.CartPage;
import com.curso.store.pages.CatalogPage;
import com.curso.store.pages.CheckoutPage;
import com.curso.store.pages.ConfirmationPage;
import com.curso.store.pages.ProductDetailPage;
import com.curso.store.pages.WishlistPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class CompraFiltradaStepDefinitions {

    @Steps
    CatalogPage catalogPage;

    @Steps
    WishlistPage wishlistPage;

    @Steps
    ProductDetailPage productDetailPage;

    @Steps
    CartPage cartPage;

    @Steps
    CheckoutPage checkoutPage;

    @Steps
    ConfirmationPage confirmationPage;

    @When("filtra la categoria {string}")
    public void filtraLaCategoria(String category) {
        catalogPage.filterByCategory(category);
    }

    @When("define el rango de precio entre {string} y {string}")
    public void defineElRangoDePrecioEntre(String min, String max) {
        catalogPage.setPriceRange(min, max);
        catalogPage.applyFilters();
    }

    @When("ordena los resultados por precio de mayor a menor")
    public void ordenaLosResultadosPorPrecioMayorAMenor() {
        catalogPage.sortByPriceDesc();
    }

    @When("ordena los resultados por precio de menor a mayor")
    public void ordenaLosResultadosPorPrecioMenorAMayor() {
        catalogPage.sortByPriceAsc();
    }

    @Then("debe ver {int} productos disponibles")
    public void debeVer_ProductosDisponibles(int expectedCount) {
        assertThat(catalogPage.visibleProductCount())
                .as("El catalogo debe mostrar exactamente " + expectedCount + " productos")
                .isEqualTo(expectedCount);
    }

    @Then("el primer resultado debe ser {string}")
    public void elPrimerResultadoDebeSer(String productName) {
        assertThat(catalogPage.firstProductName())
                .as("El primer resultado tras ordenar por precio desc debe ser el mas caro del filtro")
                .isEqualTo(productName);
    }

    @When("agrega {string} a favoritos")
    public void agregaAFavoritos(String productName) {
        catalogPage.addToWishlist(productName);
    }

    @When("abre su lista de favoritos")
    public void abreSuListaDeFavoritos() {
        wishlistPage.openWishlist();
    }

    @Then("debe ver {string} en favoritos")
    public void debeVerEnFavoritos(String productName) {
        assertThat(wishlistPage.isDisplayed())
                .as("La pagina de favoritos debe estar visible")
                .isTrue();

        assertThat(wishlistPage.hasProduct(productName))
                .as("El producto debe aparecer en la lista de favoritos")
                .isTrue();
    }

    @When("abre el detalle de {string}")
    public void abreElDetalleDe(String productName) {
        wishlistPage.openProductDetail(productName);
    }

    @When("selecciona {int} unidades del producto")
    public void seleccionaUnidadesDelProducto(int quantity) {
        assertThat(productDetailPage.isDisplayed())
                .as("El detalle del producto debe estar visible antes de seleccionar cantidad")
                .isTrue();

        productDetailPage.setQuantity(quantity);
    }

    @When("agrega el producto al carrito")
    public void agregaElProductoAlCarrito() {
        productDetailPage.addToCart();
        productDetailPage.openCart();
    }

    @Then("debe ver {string} con cantidad {int} en el carrito")
    public void debeVerConCantidadEnElCarrito(String productName, int quantity) {
        assertThat(cartPage.isDisplayed())
                .as("El carrito debe estar visible")
                .isTrue();

        assertThat(cartPage.hasProduct(productName))
                .as("El carrito debe contener " + productName)
                .isTrue();

        assertThat(cartPage.itemQuantity(productName))
                .as("La cantidad del producto en el carrito debe ser " + quantity)
                .isEqualTo(String.valueOf(quantity));
    }

    @Then("el subtotal del carrito debe ser {string}")
    public void elSubtotalDelCarritoDebeSer(String expectedSubtotal) {
        assertThat(cartPage.subtotal())
                .as("El subtotal del carrito debe reflejar el precio de 2 unidades")
                .contains(expectedSubtotal);
    }

    @When("completa el checkout seleccionando {string}")
    public void completaElCheckoutSeleccionando(String shippingMethod) {
        cartPage.proceedToCheckout();

        assertThat(checkoutPage.isDisplayed())
                .as("El checkout debe estar visible")
                .isTrue();

        checkoutPage.fillCustomerInformation();
        checkoutPage.continueToShipping();
        checkoutPage.selectShipping(shippingMethod);
        checkoutPage.continueToReview();

        assertThat(checkoutPage.reviewIsDisplayed())
                .as("La revision del pedido debe estar visible antes de confirmar")
                .isTrue();

        checkoutPage.confirmOrder();
    }

    @Then("el envio confirmado debe ser {string}")
    public void elEnvioConfirmadoDebeSer(String expectedShipping) {
        assertThat(confirmationPage.confirmedShipping())
                .as("El costo de envio confirmado debe ser " + expectedShipping)
                .contains(expectedShipping);
    }
}
