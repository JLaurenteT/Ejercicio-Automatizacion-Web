package org.example.Pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class InventoryPage extends PageObject {
    public static final Target LBL_TITLE = Target.the("Titulo del catalogo")
            .located(By.className("title"));

    public static final Target SELECT_SORT = Target.the("Filtro de ordenamiento")
            .located(By.className("product_sort_container"));

    public static final Target BTN_ADD_PRODUCT = Target.the("Boton agregar al carrito")
            .locatedBy("//div[@class='inventory_item' and .//div[text()='{0}']]//button");

    public static final Target LNK_CART = Target.the("Boton carrito de compras")
            .located(By.className("shopping_cart_link"));

    public static final Target BADGE_CART = Target.the("Contador del carrito")
            .located(By.className("shopping_cart_badge"));
}
