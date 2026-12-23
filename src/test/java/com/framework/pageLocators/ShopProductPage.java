package com.framework.pageLocators;

import org.openqa.selenium.By;

public final class ShopProductPage {
    private ShopProductPage() {
    }

    public static final By addToCartButton = By.id("add-to-cart");
    public static final By removeButton = By.id("remove");
    public static final By backToProductsButton = By.id("back-to-products");

    public static By productName(String productName) {
        return By.xpath("//*[@data-test='inventory-item-name' and normalize-space()='" + productName + "']");
    }

    public static By productPrice(String price) {
        return By.xpath("//*[@data-test='inventory-item-price' and normalize-space()='" + price + "']");
    }
}
