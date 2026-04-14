package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.tasks.RegistrarseComo;
import edu.pe.cibertec.screenplay.ui.RegistroPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;

public class RegistroStepDefinitions {

    @Given("the user navigates to the register page")
    public void theUserNavigatesToTheRegisterPage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("usuario").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/register")
        );
    }

    @When("the user fills the form with first name {string}, last name {string}, email {string}, phone {string} and password {string}")
    public void theUserFillsTheForm(String firstName, String lastName, String email,
                                    String phone, String password) {
        String uniqueEmail = "I202334297." + System.currentTimeMillis() + "@cibertec.edu.pe";
        OnStage.theActorInTheSpotlight().attemptsTo(
                RegistrarseComo.con(firstName, lastName, uniqueEmail, phone, password)
        );
    }

    @And("accepts the privacy policy")
    public void acceptsThePrivacyPolicy() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(RegistroPage.PRIVACY_POLICY)
        );
    }

    @And("clicks on continue")
    public void clicksOnContinue() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(RegistroPage.CONTINUE_BUTTON)
        );
    }
}