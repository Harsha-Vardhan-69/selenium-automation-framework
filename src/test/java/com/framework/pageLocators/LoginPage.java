package com.framework.pageLocators;

import com.framework.config.ConfigLoader;
import com.framework.utils.ElementUtil;
import org.openqa.selenium.By;

public final class LoginPage {
    private static final String PAGE_NAME = "Login page";

    private final By userId = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");

    private final ElementUtil e;

    public LoginPage(ElementUtil e) {
        this.e = e;
    }

    public LoginPage open() {
        e.openUrlAndValidate(ConfigLoader.get("login.url", ConfigLoader.getRequiredBaseUrl()), userId, PAGE_NAME,
                "Open the login page");
        e.validateOnPage(password, PAGE_NAME);
        return this;
    }

    public ShopHomePage signIn(String username, String userPassword) {
        submit(username, userPassword);
        return new ShopHomePage(e).validateLoaded();
    }

    public LoginPage signInExpectingError(String username, String userPassword, String expectedError) {
        submit(username, userPassword);
        e.validateOnPage(By.xpath("//*[@data-test='error' and normalize-space()='" + expectedError + "']"),
                "Login page with error '" + expectedError + "'");
        return this;
    }

    /**
     * Signs in with login.username and login.password from the config or environment variables.
     */
    public ShopHomePage signInAsConfiguredUser() {
        return signIn(ConfigLoader.get("login.username"), ConfigLoader.get("login.password"));
    }

    private void submit(String username, String userPassword) {
        e.type(userId, username, "Enter the username");
        e.type(password, userPassword, "Enter the password");
        e.click(loginButton, "Sign in");
    }
}
