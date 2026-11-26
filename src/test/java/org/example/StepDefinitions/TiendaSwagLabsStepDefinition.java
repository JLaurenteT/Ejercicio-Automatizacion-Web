package org.example.StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import org.example.Questions.CartBadgeCount;
import org.example.Questions.CartHasProduct;
import org.example.Questions.CheckoutCompleteMessage;
import org.example.Questions.LoginErrorMessage;
import org.example.Tasks.AddProductToCart;
import org.example.Tasks.CompleteCheckout;
import org.example.Tasks.Login;
import org.example.Tasks.NavigateToLogin;
import org.example.Tasks.OpenCart;
import org.example.Tasks.RemoveProductFromCart;
import org.example.Tasks.SortProducts;
import org.example.Utils.PreAndProsCondition;
import org.example.Utils.ScreenShot;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;
import static org.hamcrest.CoreMatchers.equalTo;

public class TiendaSwagLabsStepDefinition {

    @Given("el {actor} esta en la pagina de inicio de sesion")
    public void elUsuarioEstaEnLaPaginaDeInicioDeSesion(Actor actor) {
        actor.attemptsTo(
                NavigateToLogin.page()
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 1");
    }

    @When("inicia sesion con usuario {string} y contrasenia {string}")
    public void iniciaSesionConUsuarioYContrasenia(String username, String password) {
        theActorInTheSpotlight().attemptsTo(
                Login.withCredentials(username, password)
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 2");
    }

    @Then("visualiza el mensaje de error {string}")
    public void visualizaElMensajeDeError(String mensajeEsperado) {
        theActorInTheSpotlight().should(
                seeThat(
                        LoginErrorMessage.text(),
                        equalTo(mensajeEsperado)
                )
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 3");
    }

    @When("ordena los productos por {string}")
    public void ordenaLosProductosPor(String opcionOrdenamiento) {
        theActorInTheSpotlight().attemptsTo(
                SortProducts.byOption(opcionOrdenamiento)
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 3");
    }

    @And("agrega los productos {string} y {string} al carrito")
    public void agregaLosProductosYAlCarrito(String primerProducto, String segundoProducto) {
        theActorInTheSpotlight().attemptsTo(
                AddProductToCart.named(primerProducto),
                AddProductToCart.named(segundoProducto)
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 4");
    }

    @And("agrega el producto {string} al carrito")
    public void agregaElProductoAlCarrito(String producto) {
        theActorInTheSpotlight().attemptsTo(
                AddProductToCart.named(producto)
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 3");
    }

    @And("accede al carrito de compras")
    public void accedeAlCarritoDeCompras() {
        theActorInTheSpotlight().attemptsTo(
                OpenCart.now()
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 4");
    }

    @And("accede al carrito y elimina el producto {string}")
    public void accedeAlCarritoYEliminaElProducto(String producto) {
        theActorInTheSpotlight().attemptsTo(
                OpenCart.now(),
                RemoveProductFromCart.named(producto)
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 5");
    }

    @Then("el contador del carrito muestra {string}")
    public void elContadorDelCarritoMuestra(String cantidadEsperada) {
        theActorInTheSpotlight().should(
                seeThat(
                        CartBadgeCount.value(),
                        equalTo(cantidadEsperada)
                )
        );
    }

    @And("el producto {string} permanece en el carrito")
    public void elProductoPermaneceEnElCarrito(String producto) {
        theActorInTheSpotlight().should(
                seeThat(
                        CartHasProduct.named(producto),
                        equalTo(true)
                )
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 6");
    }

    @When("completa el checkout con nombre {string}, apellido {string} y codigo postal {string}")
    public void completaElCheckoutConNombreApellidoYCodigoPostal(String nombre, String apellido, String codigoPostal) {
        theActorInTheSpotlight().attemptsTo(
                CompleteCheckout.withCustomerInfo(nombre, apellido, codigoPostal)
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 5");
    }

    @Then("visualiza el mensaje de confirmacion {string}")
    public void visualizaElMensajeDeConfirmacion(String mensajeEsperado) {
        theActorInTheSpotlight().should(
                seeThat(
                        CheckoutCompleteMessage.text(),
                        equalTo(mensajeEsperado)
                )
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Paso 6");
    }
}
