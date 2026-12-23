package com.framework.tests;

import com.framework.config.ConfigLoader;
import com.framework.pageLocators.LoginPage;
import com.framework.pageLocators.ShopHomePage;
import org.testng.annotations.Test;

public class TC01_FrameworkBasicTest extends BaseTest {
    @Test(groups = { "smoke", "website" })
    public void frameworkBasicHomePageTest() {
        e.openUrlAndValidate(ConfigLoader.get("login.url", ConfigLoader.getRequiredBaseUrl()),
                LoginPage.userId, "Login page", "Open the login page");
        e.type(LoginPage.userId, ConfigLoader.get("login.username"), "Enter the username");
        e.type(LoginPage.password, ConfigLoader.get("login.password"), "Enter the password");
        e.click(LoginPage.loginButton, "Sign in");

        e.validateOnPage(ShopHomePage.productsHeading, "Shop home page");
        e.validateOnPage(ShopHomePage.sortDropdown, "Shop home page");
        e.validateOnPage(ShopHomePage.cartLink, "Shop home page");
        e.screenshot("tc01_shop_home");
    }
}
