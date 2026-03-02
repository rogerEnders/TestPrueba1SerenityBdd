package starter.task.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import starter.ui.registration.AlertFIeldAreRequired;

public class ShouldSeeAllFieldAreRequired implements Task {

    private final String alertaEsperada;
    public ShouldSeeAllFieldAreRequired(String alertaEsperada){
        this.alertaEsperada=alertaEsperada;

    }

    @Override
    public <T extends Actor> void performAs(T actor) {


        actor.attemptsTo(

                Ensure.that(AlertFIeldAreRequired.ALERT).text().contains(alertaEsperada)





        );

    }
}
