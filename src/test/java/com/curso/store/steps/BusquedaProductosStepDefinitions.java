package com.curso.store.steps;

import com.curso.store.pages.CatalogPage;
import com.curso.store.pages.CartPage;
import com.curso.store.pages.CheckoutPage;
import com.curso.store.pages.ConfirmationPage;
import com.curso.store.pages.LoginPage;
import com.curso.store.pages.ProductDetailPage;
import com.curso.store.pages.WishlistPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class BusquedaProductosStepDefinitions {

    private String searchedProduct;

    @Steps
    LoginPage loginPage;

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

    @Given("Carlos ha iniciado sesion en QA Store")
    public void carlosHaIniciadoSesionEnQaStore() {
        loginPage.openLoginPage();
        loginPage.clearStoreData();

        assertThat(loginPage.isDisplayed())
                .as("La pagina de login debe estar visible antes de autenticar")
                .isTrue();

        loginPage.loginAs("comprador", "compra123");

        assertThat(catalogPage.isDisplayed())
                .as("El catalogo debe mostrarse despues del login")
                .isTrue();

        assertThat(catalogPage.visibleUserName())
                .as("El header debe mostrar el nombre del comprador")
                .contains("Carlos");
    }

    @Given("Carlos ha iniciado sesión en QA Store")
    public void carlosHaIniciadoSesionEnQaStoreConAcento() {
        carlosHaIniciadoSesionEnQaStore();
    }

    @When("filtra la categoría {string}")
    public void filtraLaCategoria(String category) {
        filtraPorCategoria(category);
    }

    @When("define el rango de precio entre {string} y {string}")
    public void defineElRangoDePrecioEntreY(String min, String max) {
        estableceElRangoDePrecio(min, max);
    }

    @When("ordena los resultados por precio de mayor a menor")
    public void ordenaLosResultadosPorPrecioDeMayorAMenor() {
        ordenaPor("Precio: Mayor a Menor");
    }

    @Then("debe ver {int} productos disponibles")
    public void debeVerProductosDisponibles(int count) {
        debeVerProductosVisibles(count);
    }

    @Then("el primer resultado debe ser {string}")
    public void elPrimerResultadoDebeSer(String productName) {
        debeVerElProducto(productName);
    }

    @When("agrega {string} a favoritos")
    public void agregaAABFavoritos(String productName) {
        agregaElProductoAFavoritos(productName);
    }

    @When("abre su lista de favoritos")
    public void abreSuListaDeFavoritos() {
        abreLaListaDeFavoritos();
    }

    @Then("debe ver {string} en favoritos")
    public void debeVerEnFavoritos(String productName) {
        debeVerElProductoEnFavoritos(productName);
    }

    @When("abre el detalle de {string}")
    public void abreElDetalleDe(String productName) {
        desdeFavoritosAbreElDetalleDe(productName);
    }

    @When("selecciona {int} unidades del producto")
    public void seleccionaUnidadesDelProducto(int quantity) {
        enElDetalleEstableceCantidad(quantity);
    }

    @When("agrega el producto al carrito")
    public void agregaElProductoAlCarritoDirecto() {
        agregaElProductoDesdeDetalleAlCarrito();
        catalogPage.openCart();

        assertThat(cartPage.isDisplayed())
                .as("El carrito debe mostrarse despues de agregar un producto")
                .isTrue();
    }

    @Then("debe ver {string} con cantidad {int} en el carrito")
    public void debeVerConCantidadEnElCarrito(String productName, int quantity) {
        elCarritoDebeContenerElProductoConCantidad(productName, quantity);
    }

    @When("completa el checkout seleccionando {string}")
    public void completaElCheckoutSeleccionando(String shippingOption) {
        if (shippingOption.toLowerCase().contains("recoger")) {
            completaLaCompraConRecogidaEnTienda();
        } else {
            cartPage.proceedToCheckout();
            assertThat(checkoutPage.isDisplayed())
                    .as("El checkout debe estar visible")
                    .isTrue();
            // Fill customer information and advance through shipping step before review
            checkoutPage.fillCustomerInformation();
            checkoutPage.continueToShipping();
            checkoutPage.selectPickup();
            checkoutPage.continueToReview();
            assertThat(checkoutPage.reviewIsDisplayed())
                    .as("La revision del pedido debe estar visible")
                    .isTrue();
            checkoutPage.confirmOrder();
        }
    }

    @Then("debe ver la confirmación del pedido")
    public void debeVerLaConfirmacionDelPedidoConAcento() {
        debeVerLaConfirmacionDelPedido();
    }

    @Then("la confirmación debe incluir {string}")
    public void laConfirmacionDebeIncluirConAcento(String productName) {
        laConfirmacionDebeIncluirElProducto(productName);
    }

    @Then("el envío confirmado debe ser {string}")
    public void elEnvioConfirmadoDebeSer(String expectedShipping) {
        assertThat(confirmationPage.confirmedShippingMethod())
                .as("La confirmacion debe incluir el metodo de envio")
                .contains(expectedShipping);
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String productName) {
        searchedProduct = productName;
        catalogPage.searchFor(productName);
    }

    @When("filtra por categoria {string}")
    public void filtraPorCategoria(String category) {
        catalogPage.filterByCategory(category);
    }

    @When("establece el rango de precio {string} {string}")
    public void estableceElRangoDePrecio(String min, String max) {
        catalogPage.setPriceRange(min, max);
    }

    @When("aplica filtros")
    public void aplicaFiltros() {
        catalogPage.applyFilters();
    }

    @When("ordena por {string}")
    public void ordenaPor(String option) {
        catalogPage.sortBy(option);
    }

    @Then("debe ver {int} productos visibles")
    public void debeVerProductosVisibles(int count) {
        assertThat(catalogPage.visibleProductCount())
                .as("El catalogo debe mostrar el numero esperado de productos")
                .isEqualTo(count);
    }

    @Then("debe ver el producto {string}")
    public void debeVerElProducto(String productName) {
        assertThat(catalogPage.isProductVisible(productName))
                .as("El producto buscado debe estar visible")
                .isTrue();
    }

    @Then("debe ver un unico resultado para {string}")
    public void debeVerUnUnicoResultadoPara(String productName) {
        assertThat(catalogPage.resultsSummary())
                .as("El resumen debe indicar que solo se muestra un producto")
                .contains("Mostrando 1")
                .contains("de 18 productos");

        assertThat(catalogPage.visibleProductCount())
                .as("La grilla debe contener solo una tarjeta visible")
                .isEqualTo(1);

        assertThat(catalogPage.isProductVisible(productName))
                .as("El producto buscado debe estar visible")
                .isTrue();
    }

    @Then("debe visualizar el precio {string}")
    public void debeVisualizarElPrecio(String expectedPrice) {
        assertThat(catalogPage.priceOf(searchedProduct))
                .as("El precio visible debe corresponder al producto buscado")
                .contains(expectedPrice);
    }

    @When("agrega el producto {string} al carrito")
    public void agregaElProductoAlCarrito(String productName) {
        searchedProduct = productName;

        if (productDetailPage.isDisplayed()) {
            productDetailPage.addToCart();
        } else {
            assertThat(catalogPage.isProductVisible(productName))
                    .as("El producto debe estar visible antes de agregarlo al carrito")
                    .isTrue();

            catalogPage.addProductToCart(productName);
        }

        catalogPage.openCart();

        assertThat(cartPage.isDisplayed())
                .as("El carrito debe mostrarse despues de agregar un producto")
                .isTrue();
    }

    @When("agrega el producto {string} a favoritos")
    public void agregaElProductoAFavoritos(String productName) {
        searchedProduct = productName;

        assertThat(catalogPage.isProductVisible(productName))
                .as("El producto debe estar visible antes de marcarlo como favorito")
                .isTrue();

        catalogPage.addProductToWishlist(productName);
    }

    @When("abre la lista de favoritos")
    public void abreLaListaDeFavoritos() {
        catalogPage.openWishlist();

        assertThat(wishlistPage.isDisplayed())
                .as("La pagina de favoritos debe mostrarse")
                .isTrue();
    }

    @Then("debe ver el producto {string} en favoritos")
    public void debeVerElProductoEnFavoritos(String productName) {
        assertThat(wishlistPage.hasProduct(productName))
                .as("El producto debe estar presente en favoritos")
                .isTrue();
    }

    @When("desde favoritos abre el detalle de {string}")
    public void desdeFavoritosAbreElDetalleDe(String productName) {
        assertThat(wishlistPage.hasProduct(productName))
                .as("El producto debe estar en favoritos antes de abrir su detalle")
                .isTrue();

        wishlistPage.openProductDetail(productName);
    }

    @When("en el detalle establece cantidad {int}")
    public void enElDetalleEstableceCantidad(int quantity) {
        assertThat(productDetailPage.isDisplayed())
                .as("La pagina de detalle debe estar visible")
                .isTrue();

        productDetailPage.setQuantity(quantity);
    }

    @When("agrega el producto desde detalle al carrito")
    public void agregaElProductoDesdeDetalleAlCarrito() {
        productDetailPage.addToCart();
    }

    @When("abre el carrito")
    public void abreElCarrito() {
        catalogPage.openCart();
    }

    @Then("el carrito debe contener el producto {string} con cantidad {int}")
    public void elCarritoDebeContenerElProductoConCantidad(String productName, int quantity) {
        assertThat(cartPage.hasProduct(productName))
                .as("El carrito debe contener el producto agregado")
                .isTrue();

        assertThat(cartPage.quantityOf(productName))
                .as("La cantidad del producto en el carrito debe ser correcta")
                .isEqualTo(quantity);
    }

    @Then("el subtotal del carrito debe ser {string}")
    public void elSubtotalDelCarritoDebeSer(String expectedSubtotal) {
        assertThat(cartPage.subtotal())
                .as("El subtotal del carrito debe coincidir")
                .contains(expectedSubtotal);
    }

    @When("completa la compra con recogida en tienda")
    public void completaLaCompraConRecogidaEnTienda() {
        cartPage.proceedToCheckout();

        assertThat(checkoutPage.isDisplayed())
                .as("El checkout debe estar visible")
                .isTrue();

        // Fill customer information and continue through shipping to review
        checkoutPage.fillCustomerInformation();
        checkoutPage.continueToShipping();
        checkoutPage.selectPickup();
        checkoutPage.continueToReview();
        assertThat(checkoutPage.reviewIsDisplayed())
                .as("La revision del pedido debe estar visible")
                .isTrue();
        checkoutPage.confirmOrder();
    }

    @Then("la confirmacion de envio debe incluir {string}")
    public void laConfirmacionDeEnvioDebeIncluir(String expectedShipping) {
        assertThat(confirmationPage.confirmedShippingMethod())
                .as("La confirmacion debe incluir el metodo de envio")
                .contains(expectedShipping);
    }

    @When("agrega el producto {string} de favoritos al carrito")
    public void agregaElProductoDeFavoritosAlCarrito(String productName) {
        assertThat(wishlistPage.hasProduct(productName))
                .as("El producto debe estar en favoritos antes de agregarlo al carrito")
                .isTrue();

        wishlistPage.addProductToCart(productName);
        catalogPage.openCart();
    }

    @Then("debe ver el producto {string} en el carrito")
    public void debeVerElProductoEnElCarrito(String productName) {
        assertThat(cartPage.isDisplayed())
                .as("La pagina del carrito debe estar visible")
                .isTrue();

        assertThat(cartPage.hasProduct(productName))
                .as("El carrito debe contener el producto agregado")
                .isTrue();

        assertThat(cartPage.total())
                .as("El total del carrito debe incluir el precio del producto")
                .contains("1,299.99");
    }

    @When("completa la compra con datos de envio validos")
    public void completaLaCompraConDatosDeEnvioValidos() {
        cartPage.proceedToCheckout();

        assertThat(checkoutPage.isDisplayed())
                .as("El checkout debe estar visible")
                .isTrue();

        checkoutPage.fillCustomerInformation();
        checkoutPage.continueToShipping();
        checkoutPage.continueToReview();

        assertThat(checkoutPage.reviewIsDisplayed())
                .as("La revision del pedido debe estar visible antes de confirmar")
                .isTrue();

        assertThat(checkoutPage.reviewedProductName())
                .as("La revision del pedido debe mostrar el producto comprado")
                .contains(searchedProduct);

        checkoutPage.confirmOrder();
    }

    @Then("debe ver la confirmacion del pedido")
    public void debeVerLaConfirmacionDelPedido() {
        assertThat(confirmationPage.isDisplayed())
                .as("La pagina de confirmacion debe estar visible")
                .isTrue();

        assertThat(confirmationPage.title())
                .as("El titulo debe confirmar la compra")
                .contains("Pedido Confirmado");

        assertThat(confirmationPage.orderNumber())
                .as("La confirmacion debe mostrar un numero de orden")
                .startsWith("ORD-");

        assertThat(confirmationPage.confirmedEmail())
                .as("La confirmacion debe mostrar el correo usado en checkout")
                .contains("carlos.qa@example.com");
    }

    @Then("la confirmacion debe incluir el producto {string}")
    public void laConfirmacionDebeIncluirElProducto(String productName) {
        assertThat(confirmationPage.confirmedProductName())
                .as("La confirmacion debe listar el producto comprado")
                .contains(productName);
    }
}
