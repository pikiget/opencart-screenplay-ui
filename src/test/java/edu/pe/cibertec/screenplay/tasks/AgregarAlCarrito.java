package edu.pe.cibertec.screenplay.tasks;

import edu.pe.cibertec.screenplay.ui.CarritoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class AgregarAlCarrito implements Task {

    private final String nombreProducto;

    public AgregarAlCarrito(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public static AgregarAlCarrito llamado(String nombreProducto) {
        return new AgregarAlCarrito(nombreProducto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        List<WebElement> products = driver.findElements(
                org.openqa.selenium.By.cssSelector(".product-thumb .caption h4 a"));

        for (WebElement product : products) {
            if (product.getText().contains(nombreProducto)) {
                WebElement thumb = product.findElement(
                        org.openqa.selenium.By.xpath("./ancestor::div[@class='caption']/preceding-sibling::div[@class='image']"));
                // click en el producto para ir a la página de detalle
                product.click();
                break;
            }
        }

        // En la página de detalle, agregar al carrito
        WebElement addToCartBtn = driver.findElement(
                org.openqa.selenium.By.id("button-cart"));
        addToCartBtn.click();

        // Esperar que el carrito se actualice
        try { Thread.sleep(1500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
