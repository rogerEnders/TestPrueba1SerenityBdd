package starter.task.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import starter.ui.registration.RegisterForm;

public class DoNotSendAllRequiredInformation implements Task {


    private final  String nombreEsperado;

    private final  String apellidoEsperado;

    public DoNotSendAllRequiredInformation(String nombreEsperado,String apellidoEsperado){
        this.nombreEsperado=nombreEsperado;
        this.apellidoEsperado=apellidoEsperado;

    }



    @Override
    public <T extends Actor> void performAs(T actor) {


        actor.attemptsTo(


                Enter.theValue(nombreEsperado).into(RegisterForm.INPUT_NAME),
                Enter.theValue(apellidoEsperado).into(RegisterForm.INPUT_LASTNAME),

                Click.on(RegisterForm.BUTTON_SAVE)


        );


    }
}
