package com.framework.tests;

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

        ShopHomePage homePage = new LoginPage(e).open().signInAsConfiguredUser();

        for (Map<String, String> productRow : productRows) {
            ShopProductPage productPage = homePage.openProduct(requiredValue(productRow, "productName"))
                    .validateDetails(requiredValue(productRow, "expectedPath"),
                            requiredValue(productRow, "expectedPrice"))
                    .addToCart();
            e.screenshot(requiredValue(productRow, "screenshotName"));
            homePage = productPage.backToProducts();
        }

        ShopCartPage cartPage = homePage.openCart();
        for (Map<String, String> productRow : productRows) {
            cartPage.validateContains(requiredValue(productRow, "productName"));
        }
        e.screenshot("tc02_cart");
    }

    private String requiredValue(Map<String, String> row, String key) {
        String value = row.getOrDefault(key, "").trim();
        Assert.assertFalse(value.isEmpty(), "Expected non-blank CSV value for column '" + key + "'.");
        return value;
    }
}
