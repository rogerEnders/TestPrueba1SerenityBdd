package starter.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import starter.ui.addTransaction.AddTransactionPage;

public class GetTransacctionInfo {


    public static Question<String> getDescription(){



        return Question.about("transaction description").answeredBy(

                actor -> BrowseTheWeb.as(actor).textOf(AddTransactionPage.TRANSACTION_TABLE_XPATH)




        );

    }




}
