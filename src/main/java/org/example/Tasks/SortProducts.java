package org.example.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.InventoryPage;
import org.example.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SortProducts {
    public static Performable byOption(String sortOption) {
        return Task.where("{0} ordena los productos por " + sortOption,
                WaitUntil.the(InventoryPage.SELECT_SORT, isVisible()).forNoMoreThan(Parameters.TIEMPO_ESPERA).seconds(),
                SelectFromOptions.byVisibleText(sortOption).from(InventoryPage.SELECT_SORT)
        );
    }
}
