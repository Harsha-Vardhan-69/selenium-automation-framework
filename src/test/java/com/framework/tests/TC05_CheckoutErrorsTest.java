package com.framework.tests;

import com.framework.data.TestDataProviders;
import com.framework.pageLocators.LoginPage;
import java.util.Map;
import org.testng.annotations.Test;

public class TC05_CheckoutErrorsTest extends BaseTest {
    private static final String PRODUCT_NAME = "Sauce Labs Backpack";

    @Test(groups = { "website", "negative",
            "regression" }, dataProvider = "csv-provider", dataProviderClass = TestDataProviders.class)
    public void checkoutShowsError(Map<String, String> row) {
        new LoginPage(e).open()
                .signInAsConfiguredUser()
                .openProduct(PRODUCT_NAME)
                .addToCart()
                .openCart()
                .startCheckout()
                .enterCustomerDetails(row.get("firstName"), row.get("lastName"), row.get("postalCode"))
                .continueExpectingError(row.get("expectedError"));
        e.screenshot(row.get("screenshotName"));
    }
}
