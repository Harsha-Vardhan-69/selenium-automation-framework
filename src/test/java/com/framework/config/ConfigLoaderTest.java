package com.framework.config;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertThrows;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ConfigLoaderTest {

    @DataProvider
    public Object[][] validUrls() {
        return new Object[][] {
                { "www.example.com", "https://www.example.com" },
                { "  example.com/login ", "https://example.com/login" },
                { "http://example.com", "http://example.com" },
                { "http://localhost:8080", "http://localhost:8080" },
        };
    }

    @Test(dataProvider = "validUrls")
    public void normalizesValidUrls(String raw, String expected) {
        assertEquals(ConfigLoader.normalizeUrl(raw), expected);
    }

    @DataProvider
    public Object[][] invalidUrls() {
        return new Object[][] { { null }, { " " }, { "uat" }, { "PROD" }, { "myserver" }, { "https://bad host.com" } };
    }

    @Test(dataProvider = "invalidUrls")
    public void rejectsInvalidUrls(String raw) {
        assertThrows(IllegalStateException.class, () -> ConfigLoader.normalizeUrl(raw));
    }

    @Test
    public void readsConfigFile() {
        assertNotNull(ConfigLoader.get("wait.poll.millis"));
    }

    @Test
    public void usesDefaultForMissingKey() {
        assertEquals(ConfigLoader.get("unit.test.missing", "fallback"), "fallback");
        assertNull(ConfigLoader.get("unit.test.missing"));
    }

    @Test
    public void systemPropertyOverridesDefault() {
        System.setProperty("unit.test.override", "from system property");
        try {
            assertEquals(ConfigLoader.get("unit.test.override", "default"), "from system property");
        } finally {
            System.clearProperty("unit.test.override");
        }
    }
}
