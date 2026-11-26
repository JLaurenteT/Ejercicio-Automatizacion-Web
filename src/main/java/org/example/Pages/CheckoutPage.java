package org.example.Pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutPage extends PageObject {
    public static final Target INP_FIRST_NAME = Target.the("Input nombre")
            .located(By.id("first-name"));

    public static final Target INP_LAST_NAME = Target.the("Input apellido")
            .located(By.id("last-name"));

    public static final Target INP_POSTAL_CODE = Target.the("Input codigo postal")
            .located(By.id("postal-code"));

    public static final Target BTN_CONTINUE = Target.the("Boton Continue")
            .located(By.id("continue"));

    public static final Target BTN_FINISH = Target.the("Boton Finish")
            .located(By.id("finish"));

    public static final Target LBL_COMPLETE_HEADER = Target.the("Mensaje de compra exitosa")
            .located(By.className("complete-header"));
}
