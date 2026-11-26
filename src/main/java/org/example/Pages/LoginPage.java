package org.example.Pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("https://www.saucedemo.com/")
public class LoginPage extends PageObject {
    public static final Target INP_USERNAME = Target.the("Campo de usuario")
            .located(By.id("user-name"));

    public static final Target INP_PASSWORD = Target.the("Campo de contrasenia")
            .located(By.id("password"));

    public static final Target BTN_LOGIN = Target.the("Boton Login")
            .located(By.id("login-button"));

    public static final Target LBL_ERROR = Target.the("Mensaje de error de inicio de sesion")
            .located(By.cssSelector("[data-test='error']"));
}
