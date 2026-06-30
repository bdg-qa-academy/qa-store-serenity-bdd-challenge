package com.curso.store.steps;

import com.curso.store.pages.CatalogPage;
import com.curso.store.pages.CartPage;
import com.curso.store.pages.CheckoutPage;
import com.curso.store.pages.ConfirmationPage;
import com.curso.store.pages.LoginPage;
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

    // ---------- Bonus: usuario bloqueado ----------

    @Given("el usuario bloqueado intenta ingresar a QA Store")
    public void elUsuarioBloqueadoIntentaIngresarAQaStore() {
        loginPage.openLoginPage();
        loginPage.clearStoreData();

        assertThat(loginPage.isDisplayed())
                .as("La pagina de login debe estar visible antes de autenticar")
                .isTrue();
    }

    @When("inicia sesion con credenciales validas pero cuenta bloqueada")
    public void iniciaSesionConCredencialesValidasPeroCuentaBloqueada() {
        loginPage.loginAs("bloqueado", "bloqueado123");
    }

    @Then("la app no permite el acceso y muestra el indicador de error")
    public void laAppNoPermiteAccesoYMuestraIndicadorDeError() {
        // Ver nota de bug en busqueda_productos.feature.
        // La app marca el contenedor de error como visible pero el texto
        // queda vacio por un bug en index.html (lee result.message en lugar
        // de result.error). Validamos el comportamiento observable.
        assertThat(loginPage.isLoginErrorVisible())
                .as("El indicador de error del login debe ser visible cuando la cuenta esta bloqueada")
                .isTrue();
        assertThat(loginPage.isStillOnLoginPage())
                .as("El usuario no debe ser redirigido al catalogo cuando la cuenta esta bloqueada")
                .isTrue();
    }
}
