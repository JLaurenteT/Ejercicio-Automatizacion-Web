package org.example.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.CartPage;
import org.example.Pages.CheckoutPage;
import org.example.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompleteCheckout {
    public static Performable withCustomerInfo(String firstName, String lastName, String postalCode) {
        return Task.where("{0} completa la compra",
                WaitUntil.the(CartPage.BTN_CHECKOUT, isClickable()).forNoMoreThan(Parameters.TIEMPO_ESPERA).seconds(),
                Click.on(CartPage.BTN_CHECKOUT),
                WaitUntil.the(CheckoutPage.INP_FIRST_NAME, isVisible()).forNoMoreThan(Parameters.TIEMPO_ESPERA).seconds(),
                Enter.theValue(firstName).into(CheckoutPage.INP_FIRST_NAME),
                Enter.theValue(lastName).into(CheckoutPage.INP_LAST_NAME),
                Enter.theValue(postalCode).into(CheckoutPage.INP_POSTAL_CODE),
                Click.on(CheckoutPage.BTN_CONTINUE),
                WaitUntil.the(CheckoutPage.BTN_FINISH, isClickable()).forNoMoreThan(Parameters.TIEMPO_ESPERA).seconds(),
                Click.on(CheckoutPage.BTN_FINISH)
        );
    }
}
