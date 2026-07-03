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

    // ---------- Filtros del catalogo ----------

    @When("filtra la categoria {string}")
    public void filtraLaCategoria(String categoria) {
        // El reto trabaja sobre Auriculares; el id real de la categoria en la app es lowercase.
        String categoryId = categoria.toLowerCase();
        catalogPage.filterByCategory(categoryId);
    }

    @And("define el rango de precio entre {string} y {string}")
    public void defineElRangoDePrecioEntreY(String min, String max) {
        catalogPage.setPriceRange(min, max);
        catalogPage.applyFilters();
    }

    @And("ordena los resultados por precio de mayor a menor")
    public void ordenaLosResultadosPorPrecioDeMayorAMenor() {
        catalogPage.sortBy("price-desc");
    }

    @Then("debe ver {int} productos disponibles")
    public void debeVerProductosDisponibles(int cantidad) {
        assertThat(catalogPage.visibleProductCount())
                .as("El catalogo filtrado debe mostrar la cantidad esperada de productos")
                .isEqualTo(cantidad);
    }

    @And("el primer resultado debe ser {string}")
    public void elPrimerResultadoDebeSer(String productName) {
        assertThat(catalogPage.firstVisibleProductName())
                .as("Al ordenar por precio descendente, el primer producto debe ser el de mayor precio del filtro")
                .isEqualTo(productName);
    }

    // ---------- Favoritos ----------

    @When("agrega {string} a favoritos")
    public void agregaAFavoritos(String productName) {
        assertThat(catalogPage.isProductVisible(productName))
                .as("El producto debe estar visible en el catalogo antes de marcarlo como favorito")
                .isTrue();
        catalogPage.addProductToWishlist(productName);
    }

    @And("abre su lista de favoritos")
    public void abreSuListaDeFavoritos() {
        catalogPage.openWishlist();
    }

    @Then("debe ver {string} en favoritos")
    public void debeVerEnFavoritos(String productName) {
        assertThat(wishlistPage.isDisplayed())
                .as("La pagina de favoritos debe estar visible")
                .isTrue();
        assertThat(wishlistPage.hasProduct(productName))
                .as("El producto agregado debe figurar en la lista de favoritos")
                .isTrue();
    }

    // ---------- Detalle y compra ----------

    @When("abre el detalle de {string}")
    public void abreElDetalleDe(String productName) {
        // Volvemos al catalogo: desde favoritos el link de la tarjeta tambien va al detalle,
        // pero el reto pide partir del detalle del producto seleccionado en el catalogo
        // y la tarjeta de wishlist reutiliza el mismo data-test product-card / product-name.
        catalogPage.openProductDetail(productName);

        assertThat(productDetailPage.isDisplayed())
                .as("La pagina de detalle del producto debe estar visible")
                .isTrue();
        assertThat(productDetailPage.productName())
                .as("El detalle debe corresponder al producto solicitado")
                .isEqualTo(productName);
    }

    @And("selecciona {int} unidades del producto")
    public void seleccionaUnidadesDelProducto(int unidades) {
        productDetailPage.selectQuantity(unidades);
        assertThat(productDetailPage.currentQuantity())
                .as("La cantidad seleccionada en el detalle debe coincidir con lo solicitado")
                .isEqualTo(unidades);
    }

    @And("agrega el producto al carrito desde el detalle")
    public void agregaElProductoAlCarritoDesdeElDetalle() {
        productDetailPage.addToCart();
    }

    @And("va al carrito")
    public void vaAlCarrito() {
        catalogPage.openCart();
        assertThat(cartPage.isDisplayed())
                .as("La pagina del carrito debe estar visible")
                .isTrue();
    }

    @Then("debe ver {string} con cantidad {int} en el carrito")
    public void debeVerConCantidadEnElCarrito(String productName, int cantidad) {
        assertThat(cartPage.hasProduct(productName))
                .as("El producto debe estar en el carrito")
                .isTrue();
        assertThat(cartPage.quantityOf(productName))
                .as("La cantidad del producto en el carrito debe ser la esperada")
                .isEqualTo(cantidad);
    }

    @And("el subtotal del carrito debe ser {string}")
    public void elSubtotalDelCarritoDebeSer(String esperado) {
        assertThat(cartPage.subtotal())
                .as("El subtotal del carrito debe reflejar precio x cantidad")
                .contains(esperado);
    }

    // ---------- Checkout con Recoger en Tienda ----------

    @When("completa el checkout seleccionando {string}")
    public void completaElCheckoutSeleccionando(String metodoEnvio) {
        cartPage.proceedToCheckout();

        assertThat(checkoutPage.isDisplayed())
                .as("El checkout debe estar visible")
                .isTrue();

        checkoutPage.fillCustomerInformation();
        checkoutPage.continueToShipping();

        // Seleccion del metodo de envio segun el valor del Gherkin.
        switch (metodoEnvio) {
            case "Recoger en Tienda":
                checkoutPage.selectPickupShipping();
                break;
            case "Estandar":
                checkoutPage.selectStandardShipping();
                break;
            case "Express":
                checkoutPage.selectExpressShipping();
                break;
            default:
                throw new IllegalArgumentException("Metodo de envio no soportado: " + metodoEnvio);
        }

        checkoutPage.continueToReview();

        assertThat(checkoutPage.reviewIsDisplayed())
                .as("La revision del pedido debe estar visible antes de confirmar")
                .isTrue();
        assertThat(checkoutPage.reviewedShippingMethod())
                .as("El metodo de envio en la revision debe corresponder al seleccionado")
                .containsIgnoringCase("Tienda");
        assertThat(checkoutPage.reviewedShippingPrice())
                .as("El costo de envio para Recoger en Tienda debe ser Gratis")
                .containsIgnoringCase("Gratis");

        checkoutPage.confirmOrder();
    }

    @And("el envio confirmado debe ser {string}")
    public void elEnvioConfirmadoDebeSer(String envioEsperado) {
        assertThat(confirmationPage.confirmedShipping())
                .as("La confirmacion del pedido debe mostrar el envio esperado")
                .containsIgnoringCase(envioEsperado);
    }

    // ---------- Bonus: remocion de producto del carrito ----------

    @When("elimina {string} del carrito")
    public void eliminaDelCarrito(String productName) {
        assertThat(cartPage.hasProduct(productName))
                .as("El producto debe estar en el carrito antes de eliminarlo")
                .isTrue();
        cartPage.removeProduct(productName);
    }

    @Then("el carrito no debe contener {string}")
    public void elCarritoNoDebeContener(String productName) {
        assertThat(cartPage.hasProduct(productName))
                .as("El producto eliminado no debe seguir visible en el carrito")
                .isFalse();
    }

    @And("el carrito debe quedar vacio")
    public void elCarritoDebeQuedarVacio() {
        assertThat(cartPage.itemCount())
                .as("El carrito no debe tener items despues de eliminar el unico producto")
                .isZero();
    }
}
