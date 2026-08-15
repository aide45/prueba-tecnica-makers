package com.makerspay.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageObject {

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(css = ".inventory_list")
    private WebElement productsList;

    public void openLoginPage() {
        getDriver().get("https://www.saucedemo.com/");
        System.out.println("=== DIAGNOSTICO ===");
        System.out.println("URL actual: " + getDriver().getCurrentUrl());
        System.out.println("Titulo de la pagina: " + getDriver().getTitle());
        System.out.println("===================");
    }

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public boolean isProductsPageDisplayed() {
        return productsList.isDisplayed();
    }

    public String getErrorMessageText() {
        return errorMessage.getText();
    }

    public boolean isErrorMessageDisplayed() {
        return errorMessage.isDisplayed();
    }
}