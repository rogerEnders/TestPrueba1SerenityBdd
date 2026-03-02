package starter.task.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import starter.ui.registration.SumaryPage;

public class CheckNewAccountCreated implements Task {


    private String nombreEsperado;
    private String apellidoEsperado;


    public  CheckNewAccountCreated(String nombreEsperado,String apellidoEsperado){

        this.nombreEsperado=nombreEsperado;
        this.apellidoEsperado=apellidoEsperado;

    }



    @Override
    public <T extends Actor> void performAs(T actor) {


        actor.attemptsTo(

                Switch.toWindowTitled("Summary"),

                Ensure.that(SumaryPage.LABEL_NAME).text().containsIgnoringCase(nombreEsperado)
                ,

                Ensure.that(SumaryPage.LABEL_LASTNAME).text().containsIgnoringCase(apellidoEsperado)



        );




    }
}
