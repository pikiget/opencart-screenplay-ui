package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.ResultadosDeBusqueda;
import edu.pe.cibertec.screenplay.tasks.BuscarProducto;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class BusquedaStepDefinitions {

    @When("the user searches for the product {string}")
    public void theUserSearchesForTheProduct(String producto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                BuscarProducto.llamado(producto)
        );
    }

    @Then("the user should see at least one result with the name {string}")
    public void theUserShouldSeeAtLeastOneResultWithTheName(String nombre) {
        List<String> resultados = ResultadosDeBusqueda.obtenidos()
                .answeredBy(OnStage.theActorInTheSpotlight());
        assertThat("Debe haber al menos un resultado con: " + nombre,
                resultados, hasItem(containsString(nombre)));
    }
}
