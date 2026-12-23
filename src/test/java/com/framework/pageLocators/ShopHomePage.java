package com.framework.pageLocators;

import org.openqa.selenium.By;

public final class ShopHomePage {
    private ShopHomePage() {
    }

    public static final By productsHeading = By.xpath("//span[@data-test='title' and normalize-space()='Products']");
    public static final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    public static final By cartLink = By.cssSelector("[data-test='shopping-cart-link']");

    public static By productLink(String productName) {
        return By.xpath("//a[.//*[@data-test='inventory-item-name' and normalize-space()='" + productName + "']]");
    }
}
