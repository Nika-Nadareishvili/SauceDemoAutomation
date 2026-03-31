package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameField = By.cssSelector("#user-name");
    private final By passwordField = By.cssSelector("#password");
    private final By loginButton = By.cssSelector("#login-button");

    private final By inventoryContainer = By.id("inventory_container");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        writeText(usernameField, username);
        writeText(passwordField, password);
        click(loginButton, inventoryContainer);

        acceptAlertIfPresent();
    }
}
