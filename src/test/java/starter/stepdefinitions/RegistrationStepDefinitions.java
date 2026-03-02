package starter.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import starter.task.registration.CheckNewAccountCreated;
import starter.task.registration.DoNotSendAllRequiredInformation;
import starter.task.registration.RegisterUser;
import starter.task.registration.ShouldSeeAllFieldAreRequired;
import starter.ui.registration.RegisterPage;

import java.net.URISyntaxException;
import java.util.List;

public class RegistrationStepDefinitions {



    String nombreEsperado ;

    String apellidoEsperado ;
    String edadEsperada ;
    String emailEsperado ;
    String paisEsperado ;

    String alertaEsperada = "Por favor diligencie todos los campos";


    @Given("{actor} wants to sign up  in the application")
    //camelCase
    public void     wantsToSignUpInTheApplication(Actor actor)  {





        actor.attemptsTo(
                //Open.url(""));

                Open.browserOn(new RegisterPage()));

    }

    @When("{actor} sends the required information to sign up")
    public void sendsTheRequiredInformationToSignUp(Actor actor, DataTable userInfo){



        List<List<String>> rows =userInfo.asLists(String.class); // sacamos filas


        //sacamos las columnas por cada fila
        for (List<String> columns: rows ){
            nombreEsperado = columns.get(0);
            apellidoEsperado = columns.get(1);
            edadEsperada = columns.get(2);
            emailEsperado = columns.get(3);
            paisEsperado = columns.get(4);
        }

        actor.attemptsTo(
            new RegisterUser(nombreEsperado,apellidoEsperado,edadEsperada,emailEsperado,paisEsperado)

        );

    }

    @Then("{actor} should have a new account created")
    public void shouldHaveANewAccountCreated(Actor actor){

        actor.attemptsTo(

            new CheckNewAccountCreated(nombreEsperado,apellidoEsperado)



        );


    }


@When("{actor} does not send the required information")
    public void doesNotSendTheRequiredInformation(Actor actor){


        actor.attemptsTo(
                new DoNotSendAllRequiredInformation(nombreEsperado,apellidoEsperado)


        );



}



    @Then("{actor} should be told all field are required")
    public void shouldBeToldAllFieldAreRequired(Actor actor){


        actor.attemptsTo(


                new ShouldSeeAllFieldAreRequired(alertaEsperada)



        );


    }



}
