package com.curso.store.steps;

import com.curso.store.pages.CatalogPage;
import com.curso.store.pages.CartPage;
import com.curso.store.pages.CheckoutPage;
import com.curso.store.pages.ConfirmationPage;
import com.curso.store.pages.ProductDetailPage;
import com.curso.store.pages.WishlistPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class CompraFavoritosStepDefinitions {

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

    @And("define el rango de precio entre {string} y {string}")
    public void defineElRangoDePrecio(String minPrice, String maxPrice) {
        catalogPage.setPriceMin(minPrice);
        catalogPage.setPriceMax(maxPrice);
        catalogPage.applyFilters();
    }

    @And("ordena los resultados por precio de mayor a menor")
    public void ordenaLosResultadosPorPrecioMayorAMenor() {
        catalogPage.sortBy("Precio: Mayor a Menor");
    }

    @Then("debe ver {int} productos disponibles")
    public void debeVerProductosDisponibles(int expectedCount) {
        assertThat(catalogPage.visibleProductCount())
                .as("El numero de productos visibles debe ser " + expectedCount)
                .isEqualTo(expectedCount);
    }

    @And("el primer resultado debe ser {string}")
    public void elPrimerResultadoDebeSer(String productName) {
        assertThat(catalogPage.firstProductName_text())
                .as("El primer producto debe ser " + productName)
                .contains(productName);
    }

    @When("agrega {string} a favoritos")
    public void agregaAFavoritos(String productName) {
        catalogPage.addToWishlist(productName);
    }

    @And("abre su lista de favoritos")
    public void abreSuListaDeFavoritos() {
        catalogPage.openWishlist();

        assertThat(wishlistPage.isDisplayed())
                .as("La pagina de favoritos debe estar visible")
                .isTrue();
    }

    @Then("debe ver {string} en favoritos")
    public void debeVerEnFavoritos(String productName) {
        assertThat(wishlistPage.hasProduct(productName))
                .as("El producto " + productName + " debe estar en favoritos")
                .isTrue();
    }

    @When("abre el detalle de {string}")
    public void abreElDetalleDe(String productName) {
        // Navigate back to catalog first if needed, then open product detail
        catalogPage.openProductDetail(productName);

        assertThat(productDetailPage.isDisplayed())
                .as("La pagina de detalle del producto debe estar visible")
                .isTrue();
    }

    @And("selecciona {int} unidades del producto")
    public void seleccionaUnidadesDelProducto(int quantity) {
        productDetailPage.selectQuantity(quantity);
    }

    @And("agrega el producto al carrito")
    public void agregaElProductoAlCarrito() {
        productDetailPage.addToCart();
        catalogPage.openCart();
    }

    @Then("debe ver {string} con cantidad {int} en el carrito")
    public void debeVerConCantidadEnElCarrito(String productName, int quantity) {
        assertThat(cartPage.isDisplayed())
                .as("El carrito debe estar visible")
                .isTrue();

        assertThat(cartPage.hasProduct(productName))
                .as("El carrito debe contener " + productName)
                .isTrue();

        assertThat(cartPage.quantityOf(productName))
                .as("La cantidad del producto en el carrito debe ser " + quantity)
                .contains(String.valueOf(quantity));
    }

    @And("el subtotal del carrito debe ser {string}")
    public void elSubtotalDelCarritoDebeSer(String expectedSubtotal) {
        assertThat(cartPage.subtotal())
                .as("El subtotal del carrito debe ser " + expectedSubtotal)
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
        checkoutPage.selectShippingMethod(shippingMethod);
        checkoutPage.continueToReview();

        assertThat(checkoutPage.reviewIsDisplayed())
                .as("La revision del pedido debe estar visible antes de confirmar")
                .isTrue();

        checkoutPage.confirmOrder();
    }

    @And("la confirmacion debe incluir {string}")
    public void laConfirmacionDebeIncluir(String productName) {
        assertThat(confirmationPage.confirmedProductName())
                .as("La confirmacion debe mostrar el producto " + productName)
                .contains(productName);
    }

    @And("el envio confirmado debe ser {string}")
    public void elEnvioConfirmadoDebeSer(String expectedShipping) {
        assertThat(confirmationPage.confirmedShipping())
                .as("El envio confirmado debe ser " + expectedShipping)
                .contains(expectedShipping);
    }
}
