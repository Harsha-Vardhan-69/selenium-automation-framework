package com.framework.pageLocators;

import com.framework.utils.ElementUtil;
import org.openqa.selenium.By;

public final class ShopCheckoutPage {
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By orderCompleteHeading = By
            .xpath("//*[@data-test='complete-header' and normalize-space()='Thank you for your order!']");

    private final ElementUtil e;

    public ShopCheckoutPage(ElementUtil e) {
        this.e = e;
    }

    public ShopCheckoutPage enterCustomerDetails(String first, String last, String postal) {
        e.type(firstName, first, "Enter the first name");
        e.type(lastName, last, "Enter the last name");
        e.type(postalCode, postal, "Enter the postal code");
        return this;
    }

    public ShopCheckoutPage continueToSummary() {
        e.click(continueButton, "Continue to the order summary");
        return this;
    }

    public ShopCheckoutPage continueExpectingError(String expectedError) {
        continueToSummary();
        e.validateOnPage(By.xpath("//*[@data-test='error' and normalize-space()='" + expectedError + "']"),
                "Customer details with error '" + expectedError + "'");
        return this;
    }

    public ShopCheckoutPage validateSummary(String productName, String expectedTotal) {
        e.validateOnPage(ShopCartPage.cartItem(productName), "Order summary");
        e.validateOnPage(
                By.xpath("//*[@data-test='total-label' and normalize-space()='Total: " + expectedTotal + "']"),
                "Order summary");
        return this;
    }

    public ShopCheckoutPage finishOrder() {
        e.click(finishButton, "Finish the order");
        e.validateOnPage(orderCompleteHeading, "Order complete page");
        return this;
    }
}
