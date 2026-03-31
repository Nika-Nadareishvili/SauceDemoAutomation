package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

@Epic("Checkout Flow")
@Feature("Purchase Products")
public class CheckoutFlowTests extends BaseTest {

    @Test(description = "UC-1 Checkout Flow (one item)")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify checkout flow for a single item.")
    public void testCheckoutOneItem() {
        LoginPage loginPage = new LoginPage(getDriver());
        ProductsPage productsPage = new ProductsPage(getDriver());
        CartPage cartPage = new CartPage(getDriver());
        CheckoutInformationPage informationPage = new CheckoutInformationPage(getDriver());
        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(getDriver());
        CheckoutCompletePage completePage = new CheckoutCompletePage(getDriver());

        String product = "Sauce Labs Backpack";

        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductToCart(product);
        productsPage.goToCart();

        Assert.assertTrue(cartPage.isProductInCart(product), "Product not in cart");
        cartPage.checkout();

        informationPage.fillInformation("John", "Doe", "12345");
        overviewPage.finish();

        Assert.assertEquals(completePage.getConfirmationMessage(), "Thank you for your order!", "Incorrect confirmation message");
    }

    @Test(description = "UC-2 Checkout Flow (several items)")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify multi-item checkout flow and price validation.")
    public void testCheckoutMultiItems() {
        LoginPage loginPage = new LoginPage(getDriver());
        ProductsPage productsPage = new ProductsPage(getDriver());
        CartPage cartPage = new CartPage(getDriver());
        CheckoutInformationPage informationPage = new CheckoutInformationPage(getDriver());
        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(getDriver());
        CheckoutCompletePage completePage = new CheckoutCompletePage(getDriver());

        String product1 = "Sauce Labs Backpack";
        String product2 = "Sauce Labs Bike Light";

        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductToCart(product1);
        productsPage.addProductToCart(product2);
        productsPage.goToCart();

        Assert.assertTrue(cartPage.isProductInCart(product1), product1 + " not in cart");
        Assert.assertTrue(cartPage.isProductInCart(product2), product2 + " not in cart");
        cartPage.checkout();

        informationPage.fillInformation("Jane", "Smith", "54321");

        double expectedSubtotal = overviewPage.getSumOfItemPrices();
        double actualSubtotal = overviewPage.getSubtotal();
        Assert.assertEquals(actualSubtotal, expectedSubtotal, "Subtotal does not match sum of items");

        overviewPage.finish();
        Assert.assertEquals(completePage.getConfirmationMessage(), "Thank you for your order!", "Incorrect confirmation message");
    }
}
