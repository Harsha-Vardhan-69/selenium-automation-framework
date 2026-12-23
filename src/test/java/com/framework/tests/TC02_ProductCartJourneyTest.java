package com.framework.tests;

import com.framework.config.ConfigLoader;
import com.framework.data.CsvDataReader;
import com.framework.pageLocators.LoginPage;
import com.framework.pageLocators.ShopCartPage;
import com.framework.pageLocators.ShopHomePage;
import com.framework.pageLocators.ShopProductPage;
import com.opencsv.exceptions.CsvException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC02_ProductCartJourneyTest extends BaseTest {
    private static final String JOURNEY_DATA = "testdata/productCartJourney.csv";

    @Test(groups = { "website", "regression" })
    public void productCartJourney() throws IOException, CsvException {
        List<Map<String, String>> productRows = CsvDataReader.read(JOURNEY_DATA);
        Assert.assertFalse(productRows.isEmpty(), "Expected product data in " + JOURNEY_DATA + '.');

        signIn();

        for (Map<String, String> productRow : productRows) {
            addProductToCart(productRow);
        }

        e.click(ShopHomePage.cartLink, "Open the cart");
        e.validateCurrentUrlContains("cart.html", "Cart page");
        e.validateOnPage(ShopCartPage.checkoutButton, "Cart page");
        for (Map<String, String> productRow : productRows) {
            e.validateOnPage(ShopCartPage.cartItem(requiredValue(productRow, "productName")), "Cart page");
        }
        e.screenshot("tc02_cart");
    }

    private void signIn() {
        e.openUrlAndValidate(ConfigLoader.get("login.url", ConfigLoader.getRequiredBaseUrl()),
                LoginPage.userId, "Login page", "Open the login page");
        e.type(LoginPage.userId, ConfigLoader.get("login.username"), "Enter the username");
        e.type(LoginPage.password, ConfigLoader.get("login.password"), "Enter the password");
        e.click(LoginPage.loginButton, "Sign in");
        e.validateOnPage(ShopHomePage.productsHeading, "Shop home page");
    }

    private void addProductToCart(Map<String, String> productRow) {
        String productName = requiredValue(productRow, "productName");

        e.click(ShopHomePage.productLink(productName), "Open the " + productName + " page");
        e.validateCurrentUrlContains(requiredValue(productRow, "expectedPath"), productName);
        e.validateOnPage(ShopProductPage.productName(productName), productName);
        e.validateOnPage(ShopProductPage.productPrice(requiredValue(productRow, "expectedPrice")), productName);

        e.click(ShopProductPage.addToCartButton, "Add " + productName + " to the cart");
        e.validateOnPage(ShopProductPage.removeButton, productName);
        e.screenshot(requiredValue(productRow, "screenshotName"));

        e.click(ShopProductPage.backToProductsButton, "Return to the shop home page");
        e.validateOnPage(ShopHomePage.productsHeading, "Shop home page");
    }

    private String requiredValue(Map<String, String> row, String key) {
        String value = row.getOrDefault(key, "").trim();
        Assert.assertFalse(value.isEmpty(), "Expected non-blank CSV value for column '" + key + "'.");
        return value;
    }
}
