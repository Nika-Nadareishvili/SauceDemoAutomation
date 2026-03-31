package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }

    protected void waitForElementVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void waitForElementClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void scrollToElement(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        } catch (Exception ignored) {}
    }

    protected void click(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        wait.until(ExpectedConditions.elementToBeClickable(locator));

        try {
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    protected void writeText(By locator, String text) {
        waitForElementVisible(locator);
        scrollToElement(locator);
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement element = driver.findElement(locator);
                element.clear();
                element.sendKeys(text);
                if (element.getAttribute("value").equals(text)) {
                    return;
                }
            } catch (Exception ignored) {}
            attempts++;
            try {
                Thread.sleep(500);
            } catch (InterruptedException ignored) {}
        }
    }

    protected void click(By locator, By nextElementLocator) {
        int attempts = 0;
        final int MAX_ATTEMPTS = 5;
        while (attempts < MAX_ATTEMPTS) {
            click(locator);
            try {
                new WebDriverWait(driver, java.time.Duration.ofSeconds(5))
                        .until(ExpectedConditions.visibilityOfElementLocated(nextElementLocator));
                System.out.println("[INFO] Navigation triggered successfully via click on " + locator);
                return;
            } catch (Exception e) {
                // Fallback: try pressing Enter on the element
                try {
                    System.out.println("[WARN] Navigation heartbeat failed for " + locator + ". Retrying with ENTER key...");
                    driver.findElement(locator).sendKeys(Keys.ENTER);
                } catch (Exception ignored) {}
                attempts++;
                try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
            }
        }
        waitForElementVisible(nextElementLocator);
    }

    protected String readText(By locator) {
        waitForElementVisible(locator);
        scrollToElement(locator);
        return driver.findElement(locator).getText();
    }

    protected void acceptAlertIfPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alert found: " + alert.getText());
            alert.accept();
        } catch (TimeoutException ignored) {

        }
    }
}
