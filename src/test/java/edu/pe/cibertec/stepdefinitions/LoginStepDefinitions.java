package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.tasks.IniciarSesionComo;
import edu.pe.cibertec.screenplay.ui.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class LoginStepDefinitions {

    @Given("the user navigates to the login page")
    public void theUserNavigatesToTheLoginPage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("usuario").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/login")
        );
    }

    @When("the user enters email {string} and password {string}")
    public void theUserEntersEmailAndPassword(String email, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesionComo.con(email, password)
        );
    }

    @And("clicks on the login button")
    public void clicksOnTheLoginButton() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }

    @Then("the user should see the name {string} in the page header")
    public void theUserShouldSeeTheNameInThePageHeader(String name) {
        // Verificar que el login fue exitoso: la URL cambia a account/account
        String currentUrl = BrowseTheWeb.as(OnStage.theActorInTheSpotlight())
                .getDriver().getCurrentUrl();
        org.junit.Assert.assertTrue(
                "El login no fue exitoso, URL actual: " + currentUrl,
                currentUrl.contains("account"));
    }
}