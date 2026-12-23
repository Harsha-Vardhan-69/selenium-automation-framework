package com.framework.driver;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertThrows;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class WebDriverFactoryTest {

    @DataProvider
    public Object[][] browserNames() {
        return new Object[][] {
                { "chrome", "chrome" }, { "edge", "edge" }, { "firefox", "firefox" },
                { " Firefox ", "firefox" }, { "", "chrome" }, { null, "chrome" },
        };
    }

    @Test(dataProvider = "browserNames")
    public void acceptsSupportedBrowsers(String configured, String expected) {
        assertEquals(WebDriverFactory.normalizeBrowserName(configured), expected);
    }

    @Test
    public void rejectsUnsupportedBrowser() {
        assertThrows(IllegalStateException.class, () -> WebDriverFactory.normalizeBrowserName("safari"));
    }

    @Test
    public void firefoxRunsHeadlessOnlyWhenAsked() {
        assertTrue(WebDriverFactory.buildFirefoxOptions(true).toString().contains("-headless"));
        assertFalse(WebDriverFactory.buildFirefoxOptions(false).toString().contains("-headless"));
    }
}
