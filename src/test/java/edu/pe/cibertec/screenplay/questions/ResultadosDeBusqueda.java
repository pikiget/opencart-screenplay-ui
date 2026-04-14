package edu.pe.cibertec.screenplay.questions;

import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class ResultadosDeBusqueda implements Question<List<String>> {

    public static ResultadosDeBusqueda obtenidos() {
        return new ResultadosDeBusqueda();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        List<WebElement> elements = BrowseTheWeb.as(actor).getDriver()
                .findElements(org.openqa.selenium.By.cssSelector(".product-thumb .caption h4 a"));
        return elements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
}
