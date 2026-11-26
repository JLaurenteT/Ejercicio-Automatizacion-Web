package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import org.example.Pages.LoginPage;

public class LoginErrorMessage {
    public static Question<String> text() {
        return actor -> Text.of(LoginPage.LBL_ERROR).answeredBy(actor).trim();
    }
}
