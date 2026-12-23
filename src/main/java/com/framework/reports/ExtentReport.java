package com.framework.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.framework.config.ConfigLoader;
import com.framework.utils.ScreenshotUtil;
import java.nio.file.Path;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

/**
 * Writes test steps, screenshots and links to the HTML report for the current run.
 */
public final class ExtentReport {
    private static final Logger LOGGER = LogManager.getLogger(ExtentReport.class);
    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();
    private static ExtentReports extent;

    private ExtentReport() {
    }

    public static synchronized void createTest(String testName) {
        CURRENT_TEST.set(getExtent().createTest(testName));
    }

    public static void clearCurrentTest() {
        CURRENT_TEST.remove();
    }

    public static synchronized void flush() {
        if (extent != null) {
            extent.flush();
        }
    }

    public static void logInfo(String message) {
        log(Status.INFO, message);
    }

    public static void logPass(String message) {
        log(Status.PASS, message);
    }

    public static void logFail(String message) {
        log(Status.FAIL, message);
    }

    public static void logFail(Throwable throwable) {
        ExtentTest test = CURRENT_TEST.get();
        if (test == null) {
            LOGGER.error("Failure outside a reported test", throwable);
            return;
        }
        test.fail(throwable);
    }

    /**
     * Takes a screenshot and adds it to the report.
     *
     * @return the path relative to the HTML report, or null when the capture failed
     */
    public static String captureScreenshot(WebDriver driver, String name) {
        String relativePath = ScreenshotUtil.takeScreenshot(driver, name);
        if (relativePath == null) {
            log(Status.WARNING,
                    "Screenshot '" + name + "' failed: " + ScreenshotUtil.consumeLastFailureDetail());
            return null;
        }

        ExtentTest test = CURRENT_TEST.get();
        if (test != null) {
            test.info("Screenshot: " + escapeHtml(name)).addScreenCaptureFromPath(relativePath, name);
        }
        return relativePath;
    }

    public static void attachPathLink(String label, String path) {
        ExtentTest test = CURRENT_TEST.get();
        if (test == null) {
            LOGGER.info("{}: {}", label, path);
            return;
        }
        String href = ReportContext.relativizeFromExtentDirectory(Path.of(path));
        test.info("<a href=\"" + escapeHtml(href) + "\" target=\"_blank\">" + escapeHtml(label) + "</a>");
    }

    private static void log(Status status, String message) {
        ExtentTest test = CURRENT_TEST.get();
        if (test == null) {
            LOGGER.info("[{}] {}", status, message);
            return;
        }
        test.log(status, escapeHtml(message));
    }

    private static ExtentReports getExtent() {
        if (extent == null) {
            ExtentSparkReporter reporter = new ExtentSparkReporter(
                    ReportContext.getExtentDirectory().resolve("extent-report.html").toString());
            reporter.config().setDocumentTitle("Selenium Automation Framework");
            reporter.config().setReportName("Test Run Report");
            // Keep styles next to the report, so it also displays without internet access.
            reporter.config().setOfflineMode(true);
            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("URL", ConfigLoader.getRequiredBaseUrl());
            extent.setSystemInfo("Browser", ConfigLoader.get("browser", "chrome"));
            extent.setSystemInfo("Headless", ConfigLoader.get("headless", "false"));
        }
        return extent;
    }

    // The report renders messages as HTML, so locators and page text must be escaped.
    private static String escapeHtml(String text) {
        return String.valueOf(text).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
