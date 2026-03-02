package starter.task.addtransaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.openqa.selenium.By;
import starter.questions.GetTransacctionInfo;
import starter.ui.addTransaction.AddTransactionPage;

public class CheckNewTransaction implements Task {


    @Override
    public <T extends Actor> void performAs(T actor) {


        actor.attemptsTo(

                Ensure.that(GetTransacctionInfo.getDescription()).contains("mi practica"),

                Ensure.that(AddTransactionPage.TRANSACTION_TABLE).text().contains("5700")

        );

    }
}
