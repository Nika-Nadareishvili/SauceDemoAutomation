package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsPage extends BasePage {

    private final By shoppingCartLink = By.cssSelector(".shopping_cart_link");

    private final By cartContainer = By.id("cart_contents_container");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public ProductsPage addProductToCart(String productName) {
        String buttonId = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        click(By.id(buttonId));
        return this;
    }

    public void goToCart() {
        click(shoppingCartLink, cartContainer);
    }
}
