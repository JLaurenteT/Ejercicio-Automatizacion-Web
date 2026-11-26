package org.example.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.CartPage;
import org.example.Pages.InventoryPage;
import org.example.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class OpenCart {
    public static Performable now() {
        return Task.where("{0} abre el carrito",
                WaitUntil.the(InventoryPage.LNK_CART, isClickable()).forNoMoreThan(Parameters.TIEMPO_ESPERA).seconds(),
                Click.on(InventoryPage.LNK_CART),
                WaitUntil.the(CartPage.BTN_CHECKOUT, isVisible()).forNoMoreThan(Parameters.TIEMPO_ESPERA).seconds()
        );
    }
}
