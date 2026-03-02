package starter.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.openqa.selenium.By;
import starter.models.LoginModel;
import starter.models.TransactionModel;
import starter.task.addtransaction.AddTransaction;
import starter.task.addtransaction.CheckNewTransaction;
import starter.task.login.Login;
import starter.task.navigation.NavigateTo;
import starter.ui.addTransaction.AddTransactionPage;
import starter.util.GetInfoFromTable;

import java.util.List;

public class AddTransactionStepDefinitions {




    @Given("{actor} is logged into application")


    public void isLoggedIntoApplication(Actor actor, DataTable userLogin){


        LoginModel logito = GetInfoFromTable.getLoginCredentials(userLogin);


        actor.attemptsTo(

                NavigateTo.loginPage(),

                new Login(logito.getUsername(), logito.getPassword())

        );



    }

    @When("{actor} enters the required information for the new transaction")

    public void entersTheRequiredInformationForTheNewTransaction(Actor actor, DataTable transactionInfo){

        TransactionModel trans = GetInfoFromTable.getTransactionDate(transactionInfo);


        actor.attemptsTo(

                AddTransaction.withInfo(trans.getTrans_DATE(),trans.getTrans_AMOUNT(),trans.getTrans_DESCRIPTION())


        );


    }




    @Then("{actor} should see a new transaction in the transaction list with correct details")
    public void shouldSeeANewTransactionInTheTransaction(Actor actor){

    actor.attemptsTo(
       new CheckNewTransaction()
);
    }


}
