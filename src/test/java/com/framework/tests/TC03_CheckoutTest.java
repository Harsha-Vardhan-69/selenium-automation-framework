package com.framework.tests;

import com.framework.data.SheetNames;
import com.framework.data.TestDataProviders;
import com.framework.pageLocators.LoginPage;
import com.framework.pageLocators.ShopCheckoutPage;
import java.util.Map;
import org.testng.annotations.Test;

public class TC03_CheckoutTest extends BaseTest {

    @SheetNames({ "Login", "Products", "Checkout" })
    @Test(groups = { "website",
            "regression" }, dataProvider = "multi-sheet-provider", dataProviderClass = TestDataProviders.class)
    public void checkoutJourney(Map<String, String> login, Map<String, String> product, Map<String, String> checkout) {
        String productName = product.get("ProductName");

        ShopCheckoutPage checkoutPage = new LoginPage(e).open()
                .signIn(login.get("userID"), login.get("password"))
                .openProduct(productName)
                .addToCart()
                .openCart()
                .validateContains(productName)
                .startCheckout()
                .enterCustomerDetails(checkout.get("FirstName"), checkout.get("LastName"),
                        checkout.get("PostalCode"));
        e.screenshot("tc03_customer_details");

        checkoutPage.continueToSummary().validateSummary(productName, checkout.get("ExpectedTotal"));
        e.screenshot("tc03_order_summary");

        checkoutPage.finishOrder();
        e.screenshot("tc03_order_complete");
    }
}
