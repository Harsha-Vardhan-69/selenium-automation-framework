package com.framework.pageLocators;

import org.openqa.selenium.By;

public final class ShopCheckoutPage {
    private ShopCheckoutPage() {
    }

    public static final By firstName = By.id("first-name");
    public static final By lastName = By.id("last-name");
    public static final By postalCode = By.id("postal-code");
    public static final By continueButton = By.id("continue");
    public static final By finishButton = By.id("finish");
    public static final By orderCompleteHeading = By
            .xpath("//*[@data-test='complete-header' and normalize-space()='Thank you for your order!']");

    public static By orderTotal(String total) {
        return By.xpath("//*[@data-test='total-label' and normalize-space()='Total: " + total + "']");
    }
}
