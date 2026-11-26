package org.example.Pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage extends PageObject {
    public static final Target ITEM_PRODUCTO = Target.the("Producto en el carrito")
            .locatedBy("//div[@class='cart_item']//div[text()='{0}']");

    public static final Target BTN_REMOVE_PRODUCT = Target.the("Boton eliminar del carrito")
            .locatedBy("//div[@class='cart_item' and .//div[text()='{0}']]//button");

    public static final Target BTN_CHECKOUT = Target.the("Boton Checkout")
            .located(By.id("checkout"));
}
