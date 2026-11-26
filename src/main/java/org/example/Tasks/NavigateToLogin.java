package org.example.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import org.example.Pages.LoginPage;

public class NavigateToLogin {
    public static Performable page() {
        return Task.where("{0} abre la pagina de inicio de sesion de Swag Labs",
                Open.browserOn().the(LoginPage.class)
        );
    }
}
