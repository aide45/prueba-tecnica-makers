package com.makerspay.stepdefinitions;

import com.makerspay.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import org.openqa.selenium.WebDriver;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginStepDefinitions {

    @Managed
    WebDriver driver;

    @Steps
    LoginPage loginPage;

    @Given("el usuario entra en la página de login de SauceDemo")
    public void elUsuarioEntraEnLaPaginaDeLoginDeSauceDemo() {
        loginPage.openLoginPage();
    }

    @When("ingresa el usuario {string} y la contraseña {string}")
    public void ingresaElUsuarioYLaContrasena(String usuario, String contrasena) {
        loginPage.enterUsername(usuario);
        loginPage.enterPassword(contrasena);
    }

    @When("da clic en el botón de iniciar sesión sin ingresar usuario ni contraseña")
    public void daClicEnElBotonDeIniciarSesionSinIngresarUsuarioNiContrasena() {
        loginPage.clickLoginButton();
    }

    @And("da clic en el botón de iniciar sesión")
    public void daClicEnElBotonDeIniciarSesion() {
        loginPage.clickLoginButton();
    }

    @Then("el usuario debería ver la página de productos")
    public void elUsuarioDeberiaVerLaPaginaDeProductos() {
        assertThat(loginPage.isProductsPageDisplayed()).isTrue();
    }

    @Then("debería ver un mensaje de error indicando que las credenciales son incorrectas")
    public void deberiaVerUnMensajeDeErrorIndicandoQueLasCredencialesSonIncorrectas() {
        assertThat(loginPage.isErrorMessageDisplayed()).isTrue();
        assertThat(loginPage.getErrorMessageText()).contains("Username and password do not match");
    }

    @Then("debería ver un mensaje de error indicando que el usuario es obligatorio")
    public void deberiaVerUnMensajeDeErrorIndicandoQueElUsuarioEsObligatorio() {
        assertThat(loginPage.isErrorMessageDisplayed()).isTrue();
        assertThat(loginPage.getErrorMessageText()).contains("Username is required");
    }
}