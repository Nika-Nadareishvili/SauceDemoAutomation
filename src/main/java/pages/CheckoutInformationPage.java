package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInformationPage extends BasePage {

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By zipCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    public void fillInformation(String first, String last, String zip) {
        writeText(firstNameField, first);
        writeText(lastNameField, last);
        writeText(zipCodeField, zip);
        click(continueButton, By.id("checkout_summary_container"));
    }
}
