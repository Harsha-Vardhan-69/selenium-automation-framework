package com.framework.pageLocators;

import com.framework.utils.ElementUtil;
import org.openqa.selenium.By;

public final class ShopProductPage {
    private final By addToCartButton = By.id("add-to-cart");
    private final By removeButton = By.id("remove");
    private final By backToProductsButton = By.id("back-to-products");

    private final ElementUtil e;
    private final String productName;

    public ShopProductPage(ElementUtil e, String productName) {
        this.e = e;
        this.productName = productName;
    }

    public ShopProductPage validateLoaded() {
        // Check the button first, because the shop home page also shows the product name.
        e.validateOnPage(backToProductsButton, productName);
        e.validateOnPage(By.xpath("//*[@data-test='inventory-item-name' and normalize-space()='" + productName + "']"),
                productName);
        return this;
    }

    public ShopProductPage validateDetails(String expectedPath, String expectedPrice) {
        e.validateCurrentUrlContains(expectedPath, productName);
        e.validateOnPage(
                By.xpath("//*[@data-test='inventory-item-price' and normalize-space()='" + expectedPrice + "']"),
                productName);
        return this;
    }

    public ShopProductPage addToCart() {
        e.click(addToCartButton, "Add " + productName + " to the cart");
        e.validateOnPage(removeButton, productName);
        return this;
    }

    public ShopCartPage openCart() {
        return new ShopCartPage(e).open();
    }

    public ShopHomePage backToProducts() {
        e.click(backToProductsButton, "Return to the shop home page");
        return new ShopHomePage(e).validateLoaded();
    }
}
