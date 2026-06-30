package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends PageObject {

    private static final String QA_STORE_URL = System.getProperty(
            "qa.store.url",
            "https://bdg-tech.github.io/qa-store/"
    );

    private static final By USERNAME = By.cssSelector("[data-test='input-username']");
    private static final By PASSWORD = By.cssSelector("[data-test='input-password']");
    private static final By LOGIN_BUTTON = By.cssSelector("[data-test='btn-login']");
    private static final By LOGIN_CARD = By.cssSelector("[data-test='login-card']");
    private static final By LOGIN_ERROR = By.cssSelector("[data-test='login-error']");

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
        ((JavascriptExecutor) getDriver()).executeScript("localStorage.clear();");
    }

    @Step("Iniciar sesion con credenciales validas")
    public void loginAs(String username, String password) {
        $(USERNAME).type(username);
        $(PASSWORD).type(password);
        $(LOGIN_BUTTON).click();
    }

    @Step("Verificar que el indicador de error del login es visible")
    public boolean isLoginErrorVisible() {
        new WebDriverWait(getDriver(), Duration.ofSeconds(5))
                .until(driver -> {
                    String classAttr = driver.findElement(LOGIN_ERROR).getDomAttribute("class");
                    return classAttr != null && classAttr.contains("visible");
                });
        return true;
    }

    @Step("Verificar que la pagina sigue en login (no redirigio al catalogo)")
    public boolean isStillOnLoginPage() {
        return $(LOGIN_CARD).isVisible();
    }
}
