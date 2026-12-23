package com.framework.tests;

import com.framework.config.ConfigLoader;
import com.framework.data.SheetNames;
import com.framework.data.TestDataProviders;
import com.framework.pageLocators.LoginPage;
import com.framework.pageLocators.ShopCartPage;
import com.framework.pageLocators.ShopCheckoutPage;
import com.framework.pageLocators.ShopHomePage;
import com.framework.pageLocators.ShopProductPage;
import java.util.Map;
import org.testng.annotations.Test;

public class TC03_CheckoutTest extends BaseTest {

    @SheetNames({ "Login", "Products", "Checkout" })
    @Test(groups = { "website",
            "regression" }, dataProvider = "multi-sheet-provider", dataProviderClass = TestDataProviders.class)
    public void checkoutJourney(Map<String, String> login, Map<String, String> product, Map<String, String> checkout) {
        String productName = product.get("ProductName");

        e.openUrlAndValidate(ConfigLoader.get("login.url", ConfigLoader.getRequiredBaseUrl()),
                LoginPage.userId, "Login page", "Open the login page");
        e.type(LoginPage.userId, login.get("userID"), "Enter the username");
        e.type(LoginPage.password, login.get("password"), "Enter the password");
        e.click(LoginPage.loginButton, "Sign in");
        e.validateOnPage(ShopHomePage.productsHeading, "Shop home page");

        e.click(ShopHomePage.productLink(productName), "Open the " + productName + " page");
        e.click(ShopProductPage.addToCartButton, "Add " + productName + " to the cart");
        e.click(ShopHomePage.cartLink, "Open the cart");
        e.validateOnPage(ShopCartPage.cartItem(productName), "Cart page");
        e.click(ShopCartPage.checkoutButton, "Start the checkout");

        e.type(ShopCheckoutPage.firstName, checkout.get("FirstName"), "Enter the first name");
        e.type(ShopCheckoutPage.lastName, checkout.get("LastName"), "Enter the last name");
        e.type(ShopCheckoutPage.postalCode, checkout.get("PostalCode"), "Enter the postal code");
        e.screenshot("tc03_customer_details");
        e.click(ShopCheckoutPage.continueButton, "Continue to the order summary");

        e.validateOnPage(ShopCartPage.cartItem(productName), "Order summary");
        e.validateOnPage(ShopCheckoutPage.orderTotal(checkout.get("ExpectedTotal")), "Order summary");
        e.screenshot("tc03_order_summary");

        e.click(ShopCheckoutPage.finishButton, "Finish the order");
        e.validateOnPage(ShopCheckoutPage.orderCompleteHeading, "Order complete page");
        e.screenshot("tc03_order_complete");
    }
}
