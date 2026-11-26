package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import org.example.Pages.InventoryPage;

public class CartBadgeCount {
    public static Question<String> value() {
        return actor -> Text.of(InventoryPage.BADGE_CART).answeredBy(actor).trim();
    }
}
