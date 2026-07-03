package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class LoginPage extends PageObject {

    private static final String QA_STORE_URL = System.getProperty(
            "qa.store.url",
            "https://bdg-tech.github.io/qa-store/"
    );

    private static final By USERNAME = By.cssSelector("[data-test='input-username']");
    private static final By PASSWORD = By.cssSelector("[data-test='input-password']");
    private static final By LOGIN_BUTTON = By.cssSelector("[data-test='btn-login']");
    private static final By LOGIN_CARD = By.cssSelector("[data-test='login-card']");

    @Step("Abrir QA Store")
    public void openLoginPage() {
        openUrl(QA_STORE_URL);
    }

    @Step("Verificar que la pagina de login esta visible")
    public boolean isDisplayed() {
        return $(LOGIN_CARD).isVisible();
    }

    @Step("Limpiar datos previos de la tienda")
    public void clearStoreData() {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("try { localStorage.clear(); sessionStorage.clear(); } catch (e) {}");
        // Forzar recarga a la pagina de login para que la app re-lea el estado (ahora vacio)
        getDriver().navigate().to(QA_STORE_URL);
    }

    @Step("Iniciar sesion con credenciales validas")
    public void loginAs(String username, String password) {
        $(USERNAME).type(username);
        $(PASSWORD).type(password);
        $(LOGIN_BUTTON).click();
    }
}
