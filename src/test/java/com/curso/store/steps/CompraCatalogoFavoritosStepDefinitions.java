package com.curso.store.steps;

import com.curso.store.pages.CartPage;
import com.curso.store.pages.CatalogPage;
import com.curso.store.pages.CheckoutPage;
import com.curso.store.pages.ConfirmationPage;
import com.curso.store.pages.ProductDetailPage;
import com.curso.store.pages.WishlistPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class CompraCatalogoFavoritosStepDefinitions {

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
    public void defineElRangoDePrecio(String minimum, String maximum) {
        catalogPage.setPriceRange(minimum, maximum);
    }

    @When("ordena los resultados por precio de mayor a menor")
    public void ordenaLosResultadosPorPrecioDeMayorAMenor() {
        catalogPage.sortByPriceDescending();
    }

    @Then("debe ver {int} productos disponibles")
    public void debeVerProductosDisponibles(int expectedProducts) {
        assertThat(catalogPage.visibleProductCount())
                .as("El catalogo debe mostrar la cantidad esperada despues de filtrar")
                .isEqualTo(expectedProducts);

        assertThat(catalogPage.resultsSummary())
                .as("El resumen debe reflejar la cantidad de productos filtrados")
                .contains("Mostrando " + expectedProducts);
    }

    @Then("el primer resultado debe ser {string}")
    public void elPrimerResultadoDebeSer(String productName) {
        assertThat(catalogPage.firstVisibleProductName())
                .as("El producto mas costoso debe aparecer primero")
                .isEqualTo(productName);
    }

    @When("agrega {string} a favoritos")
    public void agregaAFavoritos(String productName) {
        catalogPage.addProductToWishlist(productName);
    }

    @When("abre su lista de favoritos")
    public void abreSuListaDeFavoritos() {
        catalogPage.openWishlist();
    }

    @Then("debe ver {string} en favoritos")
    public void debeVerEnFavoritos(String productName) {
        assertThat(wishlistPage.isDisplayed())
                .as("La pagina de favoritos debe estar visible")
                .isTrue();

        assertThat(wishlistPage.hasProduct(productName))
                .as("El producto guardado debe estar en favoritos")
                .isTrue();
    }

    @When("abre el detalle de {string}")
    public void abreElDetalleDe(String productName) {
        wishlistPage.openProductDetail(productName);

        assertThat(productDetailPage.isDisplayed())
                .as("El detalle del producto debe estar visible")
                .isTrue();

        assertThat(productDetailPage.productName())
                .as("El detalle debe corresponder al producto seleccionado")
                .isEqualTo(productName);
    }

    @When("selecciona {int} unidades del producto")
    public void seleccionaUnidadesDelProducto(int quantity) {
        productDetailPage.selectQuantity(quantity);

        assertThat(productDetailPage.selectedQuantity())
                .as("La cantidad seleccionada debe coincidir con la solicitada")
                .isEqualTo(quantity);
    }

    @When("agrega el producto al carrito desde el detalle")
    public void agregaElProductoAlCarritoDesdeElDetalle() {
        productDetailPage.addToCart();
        productDetailPage.openCart();
    }

    @Then("debe ver {string} con cantidad {int} en el carrito")
    public void debeVerConCantidadEnElCarrito(String productName, int quantity) {
        assertThat(cartPage.isDisplayed())
                .as("El carrito debe estar visible")
                .isTrue();

        assertThat(cartPage.hasProduct(productName))
                .as("El carrito debe contener el producto elegido")
                .isTrue();

        assertThat(cartPage.quantityOf(productName))
                .as("El carrito debe conservar la cantidad seleccionada")
                .isEqualTo(quantity);
    }

    @Then("el subtotal del carrito debe ser {string}")
    public void elSubtotalDelCarritoDebeSer(String expectedSubtotal) {
        assertThat(cartPage.subtotal())
                .as("El subtotal debe corresponder al precio por la cantidad")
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

        assertThat(shippingMethod)
                .as("El flujo implementado debe solicitar recoger en tienda")
                .isEqualTo("Recoger en Tienda");

        checkoutPage.selectStorePickup();
        checkoutPage.continueToReview();

        assertThat(checkoutPage.reviewIsDisplayed())
                .as("La revision del pedido debe estar visible")
                .isTrue();

        assertThat(checkoutPage.reviewedShippingMethod())
                .as("La revision debe mostrar el metodo seleccionado")
                .contains(shippingMethod);

        assertThat(checkoutPage.reviewedShippingPrice())
                .as("Recoger en tienda debe tener envio gratis")
                .contains("Gratis");

        checkoutPage.confirmOrder();
    }

    @Then("la confirmacion debe mostrar cantidad {int}")
    public void laConfirmacionDebeMostrarCantidad(int quantity) {
        assertThat(confirmationPage.confirmedProductQuantity())
                .as("La confirmacion debe conservar la cantidad comprada")
                .contains(String.valueOf(quantity));
    }

    @Then("el envio confirmado debe ser {string}")
    public void elEnvioConfirmadoDebeSer(String expectedShipping) {
        assertThat(confirmationPage.confirmedShipping())
                .as("La confirmacion debe mostrar el costo de envio esperado")
                .contains(expectedShipping);
    }
}
