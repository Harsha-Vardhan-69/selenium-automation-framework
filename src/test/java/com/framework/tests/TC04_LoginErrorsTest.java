package com.framework.tests;

import com.framework.data.TestDataProviders;
import com.framework.pageLocators.LoginPage;
import java.util.Map;
import org.testng.annotations.Test;

public class TC04_LoginErrorsTest extends BaseTest {

    @Test(groups = { "login", "negative",
            "regression" }, dataProvider = "csv-provider", dataProviderClass = TestDataProviders.class)
    public void loginShowsError(Map<String, String> row) {
        new LoginPage(e).open()
                .signInExpectingError(row.get("username"), row.get("password"), row.get("expectedError"));
        e.screenshot(row.get("screenshotName"));
    }
}
