package starter.task.addtransaction;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import starter.ui.addTransaction.AddTransactionPage;

public class AddTransaction  {






public static Performable withInfo(String trans_DATE, String trans_AMOUNT, String trans_DESCRIPTION){

    return Task.where("{0} adds a new transaction",

            Click.on(AddTransactionPage.BUTTON_ADD_TRANSACTION)
            ,
            Enter.theValue(trans_DATE).into(AddTransactionPage.INPUT_DATE),
            Enter.theValue(trans_AMOUNT).into(AddTransactionPage.INPUT_AMOUNT),
            Enter.theValue(trans_DESCRIPTION).into(AddTransactionPage.INPUT_DESCRIPTION),
            Click.on( AddTransactionPage.BUTTON_SAVE )


            );

}




}
