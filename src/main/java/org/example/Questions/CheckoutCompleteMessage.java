package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import org.example.Pages.CheckoutPage;

public class CheckoutCompleteMessage {
    public static Question<String> text() {
        return actor -> Text.of(CheckoutPage.LBL_COMPLETE_HEADER).answeredBy(actor).trim();
    }
}
