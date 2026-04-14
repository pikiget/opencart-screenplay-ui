package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {

    public static final Target PRODUCT_NAMES_HOME =
            Target.the("product names on home").located(By.cssSelector(".product-thumb .caption h4 a"));

    public static final Target ADD_TO_CART_BUTTON =
            Target.the("add to cart button").located(By.cssSelector("button[onclick*='cart.add']"));

    public static final Target CART_TOTAL =
            Target.the("cart total button").located(By.id("cart-total"));

    public static final Target CART_LINK =
            Target.the("cart link").located(By.cssSelector("a[href*='checkout/cart']"));

    public static final Target CART_PRODUCT_NAMES =
            Target.the("product names in cart").located(By.cssSelector(".table-responsive td.text-left a"));
}
