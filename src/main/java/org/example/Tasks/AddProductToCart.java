package org.example.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.InventoryPage;
import org.example.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class AddProductToCart {
    public static Performable named(String productName) {
        return Task.where("{0} agrega el producto " + productName + " al carrito",
                WaitUntil.the(InventoryPage.BTN_ADD_PRODUCT.of(productName), isClickable()).forNoMoreThan(Parameters.TIEMPO_ESPERA).seconds(),
                Click.on(InventoryPage.BTN_ADD_PRODUCT.of(productName))
        );
    }
}
