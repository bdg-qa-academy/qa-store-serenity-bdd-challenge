package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import java.text.Normalizer;
import java.util.Locale;

public class CheckoutPage extends PageObject {

    private static final By CHECKOUT_PAGE = By.cssSelector("[data-test='checkout-page']");
    private static final By FIRST_NAME = By.cssSelector("[data-test='input-firstname']");
    private static final By LAST_NAME = By.cssSelector("[data-test='input-lastname']");
    private static final By EMAIL = By.cssSelector("[data-test='input-email']");
    private static final By PHONE = By.cssSelector("[data-test='input-phone']");
    private static final By ADDRESS = By.cssSelector("[data-test='input-address']");
    private static final By CITY = By.cssSelector("[data-test='input-city']");
    private static final By ZIP = By.cssSelector("[data-test='input-zip']");
    private static final By NEXT_STEP_2 = By.cssSelector("[data-test='btn-next-step2']");
    private static final By NEXT_STEP_3 = By.cssSelector("[data-test='btn-next-step3']");
    private static final By STEP_3_PANEL = By.cssSelector("[data-test='step-3-panel']");
    private static final By REVIEW_ITEM_NAME = By.cssSelector("[data-test='review-item-name']");
    private static final By REVIEW_SHIPPING_METHOD = By.cssSelector("[data-test='review-shipping-method']");
    private static final By REVIEW_SHIPPING_PRICE = By.cssSelector("[data-test='review-shipping-price']");
    private static final By CONFIRM_ORDER = By.cssSelector("[data-test='btn-confirm-order']");

    @Step("Verificar que el checkout esta visible")
    public boolean isDisplayed() {
        return $(CHECKOUT_PAGE).isVisible();
    }

    @Step("Completar datos personales y direccion de envio")
    public void fillCustomerInformation() {
        $(FIRST_NAME).type("Carlos");
        $(LAST_NAME).type("Mendez QA");
        $(EMAIL).type("carlos.qa@example.com");
        $(PHONE).type("5512345678");
        $(ADDRESS).type("Calle Automatizacion 123");
        $(CITY).type("Bogota");
        $(ZIP).type("110111");
    }

    @Step("Continuar al metodo de envio")
    public void continueToShipping() {
        $(NEXT_STEP_2).click();
    }

    @Step("Seleccionar metodo de envio")
    public void selectShippingMethod(String shippingMethod) {
        By shippingOption = By.cssSelector("[data-test='shipping-" + shippingSlug(shippingMethod) + "']");
        var option = $(shippingOption);
        ((JavascriptExecutor) getDriver()).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                option
        );
        option.click();
    }

    @Step("Continuar a revision del pedido")
    public void continueToReview() {
        $(NEXT_STEP_3).click();
    }

    @Step("Verificar que la revision del pedido esta visible")
    public boolean reviewIsDisplayed() {
        return $(STEP_3_PANEL).isVisible();
    }

    @Step("Leer producto en revision del pedido")
    public String reviewedProductName() {
        return $(REVIEW_ITEM_NAME).getText();
    }

    @Step("Leer metodo de envio en revision")
    public String reviewedShippingMethod() {
        return $(REVIEW_SHIPPING_METHOD).getText();
    }

    @Step("Leer costo de envio en revision")
    public String reviewedShippingPrice() {
        return $(REVIEW_SHIPPING_PRICE).getText();
    }

    @Step("Confirmar pedido")
    public void confirmOrder() {
        var button = $(CONFIRM_ORDER);
        ((JavascriptExecutor) getDriver()).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                button
        );
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", button);
    }

    private String shippingSlug(String shippingMethod) {
        String normalized = Normalizer.normalize(shippingMethod, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .trim();

        if (normalized.contains("recoger") || normalized.contains("tienda")) {
            return "pickup";
        }
        if (normalized.contains("express")) {
            return "express";
        }
        return "standard";
    }
}
