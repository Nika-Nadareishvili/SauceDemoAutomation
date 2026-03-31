package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By checkoutButton = By.cssSelector("#checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductInCart(String productName) {
        String xpath = String.format("//div[@data-test='inventory-item-name' and text()='%s']", productName);
        return !driver.findElements(By.xpath(xpath)).isEmpty();
    }

    public void checkout() {
        click(checkoutButton, By.id("first-name"));
    }
}
