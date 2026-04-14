package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.ContadorDelCarrito;
import edu.pe.cibertec.screenplay.tasks.AgregarAlCarrito;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class CarritoStepDefinitions {

    @When("the user adds the product {string} to the cart")
    public void theUserAddsTheProductToTheCart(String producto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.llamado(producto)
        );
    }

    @Then("the cart should show {string}")
    public void theCartShouldShow(String expectedText) {
        String cartText = ContadorDelCarrito.actual()
                .answeredBy(OnStage.theActorInTheSpotlight());
        assertThat("El carrito debe mostrar: " + expectedText,
                cartText, containsString(expectedText));
    }

    @And("navigates to the cart")
    public void navigatesToTheCart() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=checkout/cart")
        );
    }

    @Then("the user should see the product {string} in the cart list")
    public void theUserShouldSeeTheProductInTheCartList(String producto) {
        List<WebElement> cartItems = BrowseTheWeb.as(OnStage.theActorInTheSpotlight())
                .getDriver()
                .findElements(org.openqa.selenium.By.cssSelector(".table-responsive td.text-left a"));
        boolean found = cartItems.stream()
                .anyMatch(e -> e.getText().contains(producto));
        assertThat("El producto " + producto + " debe estar en el carrito", found, is(true));
    }
}
