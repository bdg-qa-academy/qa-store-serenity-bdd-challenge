package com.curso.store.steps;

import com.curso.store.pages.CartPage;
import com.curso.store.pages.CatalogPage;
import com.curso.store.pages.CheckoutPage;
import com.curso.store.pages.ConfirmationPage;
import com.curso.store.pages.LoginPage;
import com.curso.store.pages.ProductDetailPage;
import com.curso.store.pages.WishlistPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class CompraProductosStepDefinitions {
 
    @Steps
    CatalogPage catalogPage;
 
    @Steps
    ProductDetailPage productDetailPage;
 
    @Steps
    WishlistPage wishlistPage;
 
    @Steps
    CartPage cartPage;
 
    @Steps
    CheckoutPage checkoutPage;
 
    @Steps
    ConfirmationPage confirmationPage;
 
    @When("filtra por categoría {string}")
    public void filtraPorCategoria(String categoryName) {
        catalogPage.filterByCategory(categoryName);
    }
 
    @And("define el rango de precio entre {string} y {string}")
    public void defineElRangoDePrecioEntre(String minPrice, String maxPrice) {
        catalogPage.setPriceRange(minPrice, maxPrice);
    }
 
    @And("ordena los resultados por {string}")
    public void ordenaLosResultadosPor(String sortOption) {
        catalogPage.sortBy(sortOption);
    }
 
    @Then("debe ver {int} productos disponibles")
    public void debeVerProductosDisponibles(int expectedCount) {
        assertThat(catalogPage.visibleProductCount())
                .as("La grilla debe mostrar la cantidad esperada de productos filtrados")
                .isEqualTo(expectedCount);
    }
 
    @And("el primer resultado debe ser {string}")
    public void elPrimerResultadoDebeSer(String productName) {
        assertThat(catalogPage.firstProductName())
                .as("El primer producto debe corresponder al orden aplicado")
                .isEqualTo(productName);
    }
 
    @When("agrega {string} a favoritos")
    public void agregaAFavoritos(String productName) {
        catalogPage.addToWishlist(productName);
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
                .as("El producto agregado debe estar en la lista de favoritos")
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
 
    @And("selecciona la cantidad {string} unidades del producto")
    public void seleccionaLaCantidadUnidadesDelProducto(String quantity) {
        productDetailPage.setQuantity(Integer.parseInt(quantity));
    }
 
    @And("agrega el producto al carrito")
    public void agregaElProductoAlCarrito() {
        productDetailPage.addToCart();
        productDetailPage.openCart();
    }
 
    @Then("debe ver {string} con cantidad {string} en el carrito")
    public void debeVerConCantidadEnElCarrito(String productName, String quantity) {
        assertThat(cartPage.isDisplayed())
                .as("La pagina del carrito debe estar visible")
                .isTrue();
 
        assertThat(cartPage.hasProduct(productName))
                .as("El carrito debe contener el producto agregado desde el detalle")
                .isTrue();
 
        assertThat(cartPage.quantityOf(productName))
                .as("La cantidad del producto en el carrito debe ser la seleccionada en el detalle")
                .isEqualTo(quantity);
    }
 
    @And("el subtotal del carrito debe ser {string}")
    public void elSubtotalDelCarritoDebeSer(String expectedSubtotal) {
        assertThat(cartPage.subtotal())
                .as("El subtotal del carrito debe corresponder al precio unitario por la cantidad seleccionada")
                .contains(expectedSubtotal);
    }
 
    @When("completa el checkout seleccionado {string}")
    public void completaElCheckoutSeleccionado(String shippingMethod) {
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

    @And("la confirmacion debe incluir {string} con cantidad {string}")
    public void laConfirmacionDebeIncluirConCantidad(String productName, String quantity) {
        assertThat(confirmationPage.confirmedProductName())
                .as("La confirmacion debe listar el producto comprado")
                .contains(productName);
 
        assertThat(confirmationPage.confirmedProductQuantity())
                .as("La confirmacion debe mostrar la cantidad comprada")
                .contains(quantity);
    }
 
    @And("el envío confirmado debe ser {string}")
    public void elEnvioConfirmadoDebeSer(String expectedShipping) {
        assertThat(confirmationPage.confirmedShippingCost())
                .as("El envio confirmado debe corresponder al metodo seleccionado en checkout")
                .contains(expectedShipping);
    }
}