package com.framework.pageLocators;

import org.openqa.selenium.By;

public final class ShopCartPage {
    private ShopCartPage() {
    }

    public static final By checkoutButton = By.id("checkout");

    public static By cartItem(String productName) {
        return By.xpath("//*[@data-test='inventory-item']//*[@data-test='inventory-item-name' and normalize-space()='"
                + productName + "']");
    }
}
