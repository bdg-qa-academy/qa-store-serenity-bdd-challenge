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
    private String selectedProduct;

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
    @Given("Carlos ha iniciado sesión en QA Store")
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

    @When("busca el producto {string}")
    public void buscaElProducto(String productName) {
        searchedProduct = productName;
        catalogPage.searchFor(productName);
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

    @When("filtra la categoría {string}")
    public void filtraLaCategoria(String categoryName) {
        catalogPage.filterByCategory(categoryName);
    }

    @When("define el rango de precio entre {string} y {string}")
    public void defineElRangoDePrecioEntre(String minPrice, String maxPrice) {
        catalogPage.definePriceRange(minPrice, maxPrice);
    }

    @When("ordena los resultados por precio de mayor a menor")
    public void ordenaLosResultadosPorPrecioDeMayorAMenor() {
        catalogPage.sortByPriceDescending();
    }

    @Then("debe ver {int} productos disponibles")
    public void debeVerProductosDisponibles(int expectedProducts) {
        assertThat(catalogPage.visibleProductCount())
                .as("El filtro aplicado debe dejar la cantidad esperada de productos visibles")
                .isEqualTo(expectedProducts);

        assertThat(catalogPage.resultsSummary())
                .as("El resumen debe indicar la cantidad de productos filtrados")
                .contains("Mostrando " + expectedProducts);
    }

    @Then("el primer resultado debe ser {string}")
    public void elPrimerResultadoDebeSer(String expectedProduct) {
        selectedProduct = expectedProduct;

        assertThat(catalogPage.firstVisibleProductName())
                .as("El ordenamiento descendente por precio debe dejar primero el producto esperado")
                .isEqualTo(expectedProduct);
    }

    @When("agrega {string} a favoritos")
    public void agregaAFavoritos(String productName) {
        selectedProduct = productName;

        assertThat(catalogPage.isProductVisible(productName))
                .as("El producto debe estar visible antes de marcarlo como favorito")
                .isTrue();

        catalogPage.addProductToWishlist(productName);
    }

    @When("abre su lista de favoritos")
    public void abreSuListaDeFavoritos() {
        catalogPage.openWishlist();

        assertThat(wishlistPage.isDisplayed())
                .as("La pagina de favoritos debe estar visible")
                .isTrue();
    }

    @Then("debe ver {string} en favoritos")
    public void debeVerEnFavoritos(String productName) {
        assertThat(wishlistPage.containsProduct(productName))
                .as("El producto marcado debe quedar disponible en favoritos")
                .isTrue();
    }

    @When("abre el detalle de {string}")
    public void abreElDetalleDe(String productName) {
        selectedProduct = productName;
        wishlistPage.openProductDetail(productName);

        assertThat(productDetailPage.isDisplayed())
                .as("La pagina de detalle debe estar visible")
                .isTrue();

        assertThat(productDetailPage.productName())
                .as("El detalle debe corresponder al producto seleccionado")
                .isEqualTo(productName);
    }

    @When("selecciona {int} unidades del producto")
    public void seleccionaUnidadesDelProducto(int quantity) {
        productDetailPage.selectQuantity(quantity);
    }

    @When("agrega el producto al carrito")
    public void agregaElProductoAlCarritoDesdeDetalle() {
        productDetailPage.addToCart();
        productDetailPage.openCart();
    }

    @When("agrega el producto {string} al carrito")
    public void agregaElProductoAlCarrito(String productName) {
        searchedProduct = productName;

        assertThat(catalogPage.isProductVisible(productName))
                .as("El producto debe estar visible antes de agregarlo al carrito")
                .isTrue();

        catalogPage.addProductToCart(productName);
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

    @Then("debe ver {string} con cantidad {int} en el carrito")
    public void debeVerConCantidadEnElCarrito(String productName, int expectedQuantity) {
        assertThat(cartPage.isDisplayed())
                .as("La pagina del carrito debe estar visible")
                .isTrue();

        assertThat(cartPage.hasProduct(productName))
                .as("El carrito debe contener el producto agregado")
                .isTrue();

        assertThat(cartPage.quantityOf(productName))
                .as("La cantidad del producto en carrito debe coincidir con la seleccionada")
                .isEqualTo(expectedQuantity);
    }

    @Then("el subtotal del carrito debe ser {string}")
    public void elSubtotalDelCarritoDebeSer(String expectedSubtotal) {
        assertThat(cartPage.subtotal())
                .as("El subtotal debe reflejar precio unitario por cantidad seleccionada")
                .contains(expectedSubtotal);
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

        assertThat(checkoutPage.reviewedProductName())
                .as("La revision del pedido debe mostrar el producto comprado")
                .contains(selectedProduct);

        assertThat(checkoutPage.reviewedShippingMethod())
                .as("La revision debe mostrar el metodo de envio seleccionado")
                .contains(shippingMethod);

        assertThat(checkoutPage.reviewedShippingPrice())
                .as("El metodo Recoger en Tienda debe mostrar envio Gratis")
                .contains("Gratis");

        checkoutPage.confirmOrder();
    }

    @Then("debe ver la confirmacion del pedido")
    @Then("debe ver la confirmación del pedido")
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

    @Then("la confirmación debe incluir {string}")
    public void laConfirmacionDebeIncluir(String productName) {
        assertThat(confirmationPage.confirmedProductName())
                .as("La confirmacion debe listar el producto comprado")
                .contains(productName);
    }

    @Then("el envío confirmado debe ser {string}")
    public void elEnvioConfirmadoDebeSer(String expectedShippingCost) {
        assertThat(confirmationPage.confirmedShipping())
                .as("La confirmacion debe mostrar el costo de envio esperado")
                .contains(expectedShippingCost);
    }
}
