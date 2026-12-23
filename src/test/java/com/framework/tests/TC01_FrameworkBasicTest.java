package com.framework.tests;

import com.framework.pageLocators.LoginPage;
import org.testng.annotations.Test;

public class TC01_FrameworkBasicTest extends BaseTest {
    @Test(groups = { "smoke", "website" })
    public void frameworkBasicHomePageTest() {
        new LoginPage(e).open().signInAsConfiguredUser();
        e.screenshot("tc01_shop_home");
    }
}
