package starter.task.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.actions.Upload;
import net.serenitybdd.screenplay.targets.Target;
import starter.ui.registration.RegisterForm;

import java.net.URISyntaxException;

public class RegisterUser implements Task {
    private final String nombreEsperado;

    private final String apellidoEsperado ;
    private final  String edadEsperada ;
    private final String emailEsperado ;
    private final String paisEsperado ;


    public  RegisterUser(String nombreEsperado,String apellidoEsperado,String edadEsperada,String emailEsperado,String paisEsperado){

        this.nombreEsperado = nombreEsperado;
        this.apellidoEsperado= apellidoEsperado;
       this.edadEsperada =edadEsperada;

       this.emailEsperado =emailEsperado;

        this.paisEsperado = paisEsperado ;





    }




    @Override
    public <T extends Actor> void performAs(T actor) {

        try {
            actor.attemptsTo(

                    Enter.theValue(nombreEsperado).into(RegisterForm.INPUT_NAME),
                    Enter.theValue(apellidoEsperado).into(RegisterForm.INPUT_LASTNAME),
                    Enter.theValue(edadEsperada).into(RegisterForm.INPUT_AGE),

                    SelectFromOptions.byVisibleText(paisEsperado).from(RegisterForm.SELECT_COUNTRY),
                    Click.on(RegisterForm.INPUT_SEX),

                    Enter.theValue(emailEsperado).into(RegisterForm.INPUT_EMAIL),
                    Click.on(RegisterForm.INPUT_MONDAY),
                    Upload.theClasspathResource("pictures/suzuki.png").to(RegisterForm.INPUT_PICTURE),
                    Click.on(RegisterForm.BUTTON_SAVE)

            );
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }


    }
}
