package com.curso.store.steps;

import com.curso.store.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class InicioSesionStepDefinitions {

    @Steps
    LoginPage loginPage;

    @Given("Roberto intenta iniciar sesion con su cuenta bloqueada")
    public void robertoIntentaIniciarSesionConSuCuentaBloqueada() {
        loginPage.openLoginPage();
        loginPage.clearStoreData();

        assertThat(loginPage.isDisplayed())
                .as("La pagina de login debe estar visible antes de autenticar")
                .isTrue();

        loginPage.loginAs("bloqueado", "bloqueado123");
    }

    @Then("debe permanecer en la pagina de inicio de sesion")
    public void debePermanecerEnLaPaginaDeInicioDeSesion() {
        assertThat(loginPage.isDisplayed())
                .as("Una cuenta bloqueada no debe acceder al catalogo")
                .isTrue();
    }
}
