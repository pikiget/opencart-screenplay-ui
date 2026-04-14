package edu.pe.cibertec.screenplay.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class ContadorDelCarrito implements Question<String> {

    public static ContadorDelCarrito actual() {
        return new ContadorDelCarrito();
    }

    @Override
    public String answeredBy(Actor actor) {
        return BrowseTheWeb.as(actor).getDriver()
                .findElement(org.openqa.selenium.By.id("cart-total"))
                .getText();
    }
}
