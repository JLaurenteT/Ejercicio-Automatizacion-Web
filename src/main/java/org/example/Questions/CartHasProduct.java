package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import org.example.Pages.CartPage;

public class CartHasProduct {
    public static Question<Boolean> named(String productName) {
        return actor -> Visibility.of(CartPage.ITEM_PRODUCTO.of(productName)).answeredBy(actor);
    }
}
