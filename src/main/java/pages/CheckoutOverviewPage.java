package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckoutOverviewPage extends BasePage {

    private final By itemPrice = By.cssSelector("[data-test='inventory-item-price']");
    private final By subtotalLabel = By.cssSelector("[data-test='subtotal-label']");
    private final By finishButton = By.cssSelector("#finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public double getSubtotal() {
        String subtotalText = readText(subtotalLabel);
        return Double.parseDouble(subtotalText.replace("Item total: $", ""));
    }

    public double getSumOfItemPrices() {
        List<WebElement> prices = driver.findElements(itemPrice);
        double sum = 0;
        for (WebElement price : prices) {
            sum += Double.parseDouble(price.getText().replace("$", ""));
        }
        return sum;
    }

    public void finish() {
        click(finishButton, By.id("checkout_complete_container"));
    }
}
