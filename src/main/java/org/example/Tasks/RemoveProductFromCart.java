package org.example.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.CartPage;
import org.example.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class RemoveProductFromCart {
    public static Performable named(String productName) {
        return Task.where("{0} elimina el producto " + productName + " del carrito",
                WaitUntil.the(CartPage.BTN_REMOVE_PRODUCT.of(productName), isClickable()).forNoMoreThan(Parameters.TIEMPO_ESPERA).seconds(),
                Click.on(CartPage.BTN_REMOVE_PRODUCT.of(productName))
        );
    }
}
