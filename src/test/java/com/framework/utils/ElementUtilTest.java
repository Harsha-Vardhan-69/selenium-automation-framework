package com.framework.utils;

import static org.testng.Assert.assertTrue;

import java.lang.reflect.Proxy;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class ElementUtilTest {

    @Test
    public void staysDisplayedWhenPageChangesRightAfterTheWait() {
        AtomicInteger checks = new AtomicInteger();
        WebElement element = fake(WebElement.class, () -> {
            if (checks.incrementAndGet() > 1) {
                throw new StaleElementReferenceException("The page changed");
            }
            return true;
        });
        WebDriver driver = fake(WebDriver.class, () -> element);

        assertTrue(new ElementUtil(driver).isElementDisplayed(By.id("any")));
    }

    // Answers every method call with the same result.
    private static <T> T fake(Class<T> type, Supplier<Object> result) {
        return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[] { type },
                (proxy, method, args) -> result.get()));
    }
}
