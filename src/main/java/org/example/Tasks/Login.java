package org.example.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.LoginPage;
import org.example.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Login {
    public static Performable withCredentials(String username, String password) {
        return Task.where("{0} inicia sesion",
                WaitUntil.the(LoginPage.INP_USERNAME, isVisible()).forNoMoreThan(Parameters.TIEMPO_ESPERA).seconds(),
                Enter.theValue(username).into(LoginPage.INP_USERNAME),
                Enter.theValue(password).into(LoginPage.INP_PASSWORD),
                Click.on(LoginPage.BTN_LOGIN)
        );
    }
}
