package com.framework.pageLocators;

import com.framework.utils.ElementUtil;
import org.openqa.selenium.By;

public final class ShopHomePage {
    private static final String PAGE_NAME = "Shop home page";

    private final By productsHeading = By.xpath("//span[@data-test='title' and normalize-space()='Products']");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");

    private final ElementUtil e;

    public ShopHomePage(ElementUtil e) {
        this.e = e;
    }

    public ShopHomePage validateLoaded() {
        e.validateOnPage(productsHeading, PAGE_NAME);
        e.validateOnPage(sortDropdown, PAGE_NAME);
        e.validateOnPage(ShopCartPage.CART_LINK, PAGE_NAME);
        return this;
    }

    public ShopProductPage openProduct(String productName) {
        e.click(productLink(productName), "Open the " + productName + " page");
        return new ShopProductPage(e, productName).validateLoaded();
    }

    public ShopCartPage openCart() {
        return new ShopCartPage(e).open();
    }

    private By productLink(String productName) {
        return By.xpath("//a[.//*[@data-test='inventory-item-name' and normalize-space()='" + productName + "']]");
    }
}
