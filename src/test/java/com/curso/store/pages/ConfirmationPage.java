package com.curso.store.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ConfirmationPage extends PageObject {

    private static final By CONFIRMATION_CARD = By.cssSelector("[data-test='confirmation-card']");
    private static final By CONFIRMATION_TITLE = By.cssSelector("[data-test='confirmation-title']");
    private static final By ORDER_NUMBER = By.cssSelector("[data-test='order-number']");
    private static final By CONFIRMATION_ITEM_NAME = By.cssSelector("[data-test='confirmation-item-name']");
    private static final By CONFIRMATION_EMAIL = By.cssSelector("[data-test='confirmation-email']");
    private static final By CONFIRMATION_ITEM_QTY = By.cssSelector("[data-test='confirmation-item-qty']");
    private static final By CONFIRMATION_SHIPPING = By.cssSelector("[data-test='confirmation-shipping']");

    @Step("Verificar que la confirmacion esta visible")
    public boolean isDisplayed() {
        return $(CONFIRMATION_CARD).isVisible();
    }

    @Step("Leer titulo de confirmacion")
    public String title() {
        return $(CONFIRMATION_TITLE).getText();
    }

    @Step("Leer numero de orden")
    public String orderNumber() {
        return $(ORDER_NUMBER).getText();
    }

    @Step("Leer producto confirmado")
    public String confirmedProductName() {
        return $(CONFIRMATION_ITEM_NAME).getText();
    }

    @Step("Leer correo confirmado")
    public String confirmedEmail() {
        return $(CONFIRMATION_EMAIL).getText();
    }

    @Step("Leer cantidad confirmada del producto")
    public String confirmedProductQuantity() {
        return $(CONFIRMATION_ITEM_QTY).getText();
    }

    @Step("Leer costo de envio confirmado")
    public String confirmedShippingCost() {
        return $(CONFIRMATION_SHIPPING).getText();
    }
}
