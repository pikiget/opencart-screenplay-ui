package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.ui.RegistroPage;
import edu.pe.cibertec.screenplay.ui.LoginPage;
import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CommonStepDefinitions {

    @Given("the user is on the OpenCart home page")
    public void theUserIsOnTheOpenCartHomePage() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("usuario").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/")
        );
    }

    @Then("the user should see the message {string}")
    public void theUserShouldSeeTheMessage(String expectedMessage) {
        // Busca el mensaje en la página según el contexto
        List<WebElement> elements = BrowseTheWeb.as(OnStage.theActorInTheSpotlight())
                .getDriver()
                .findElements(By.cssSelector(
                        "#content h1, .alert-danger, #content p, .alert-success"));
        boolean found = elements.stream()
                .anyMatch(e -> e.getText().contains(expectedMessage));
        if (!found) {
            // fallback: buscar en todo el body
            String body = BrowseTheWeb.as(OnStage.theActorInTheSpotlight())
                    .getDriver().findElement(By.tagName("body")).getText();
            org.junit.Assert.assertTrue(
                    "No se encontró el mensaje esperado: " + expectedMessage,
                    body.contains(expectedMessage));
        }
    }
}
