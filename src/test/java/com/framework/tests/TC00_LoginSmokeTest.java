package com.framework.tests;

import com.framework.pageLocators.LoginPage;
import org.testng.annotations.Test;

public class TC00_LoginSmokeTest extends BaseTest {

    @Test(groups = { "smoke", "login" })
    public void loginPageShowsRequiredFields() {
        new LoginPage(e).open();
        e.screenshot("login_page_smoke");
    }

}
