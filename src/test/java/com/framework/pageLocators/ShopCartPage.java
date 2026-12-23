package com.framework.pageLocators;

import com.framework.utils.ElementUtil;
import org.openqa.selenium.By;

public final class ShopCartPage {
    // Shown in the header of every shop page.
    static final By CART_LINK = By.cssSelector("[data-test='shopping-cart-link']");

    private static final String PAGE_NAME = "Cart page";

    private final By checkoutButton = By.id("checkout");

    private final ElementUtil e;

    public ShopCartPage(ElementUtil e) {
        this.e = e;
    }

    public ShopCartPage open() {
        e.click(CART_LINK, "Open the cart");
        e.validateCurrentUrlContains("cart.html", PAGE_NAME);
        e.validateOnPage(checkoutButton, PAGE_NAME);
        return this;
    }

    public ShopCartPage validateContains(String productName) {
        e.validateOnPage(cartItem(productName), PAGE_NAME);
        return this;
    }

    public ShopCheckoutPage startCheckout() {
        e.click(checkoutButton, "Start the checkout");
        return new ShopCheckoutPage(e);
    }

    // The order summary lists products with the same markup.
    static By cartItem(String productName) {
        return By.xpath("//*[@data-test='inventory-item']//*[@data-test='inventory-item-name' and normalize-space()='"
                + productName + "']");
    }
}
