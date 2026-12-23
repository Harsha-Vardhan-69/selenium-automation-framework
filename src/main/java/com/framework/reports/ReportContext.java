package com.framework.reports;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.logging.log4j.core.config.Configurator;

/**
 * Owns the folder layout for one test run: Reports/Run_&lt;timestamp&gt;/...
 */
public final class ReportContext {
    private static final String LOG_FILE_PROPERTY = "framework.log.file";
    private static final Path RUN_DIRECTORY = Path.of("Reports",
            "Run_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")))
            .toAbsolutePath();
    private static final ThreadLocal<String> CURRENT_TEST_FOLDER = new ThreadLocal<>();

    static {
        // log4j2.xml reads this property. Log4j may already be running, so reload its config.
        if (System.getProperty(LOG_FILE_PROPERTY) == null) {
            System.setProperty(LOG_FILE_PROPERTY,
                    getDirectory("Logs").resolve("framework.log").toString().replace('\\', '/'));
            Configurator.reconfigure();
        }
    }

    private ReportContext() {
    }

    public static void setCurrentTestFolder(String folderName) {
        CURRENT_TEST_FOLDER.set(folderName);
    }

    public static String getCurrentTestFolder() {
        return CURRENT_TEST_FOLDER.get();
    }

    public static void clearCurrentTestFolder() {
        CURRENT_TEST_FOLDER.remove();
    }

    public static Path getExtentDirectory() {
        return getDirectory("Extent Reports");
    }

    /**
     * Screenshot folder for the running test, or the fallback folder when no test is active.
     */
    public static Path getScreenshotDirectory(String fallbackFolder) {
        String testFolder = getCurrentTestFolder();
        return getDirectory("Screenshots", testFolder == null || testFolder.isBlank() ? fallbackFolder : testFolder);
    }

    public static Path getSourcesDirectory() {
        return getDirectory("Sources");
    }

    public static Path getFailureLogsDirectory() {
        return getDirectory("Logs", "Failures");
    }

    /**
     * Path relative to the HTML report, so links keep working when the run folder is moved.
     */
    public static String relativizeFromExtentDirectory(Path target) {
        return getExtentDirectory().relativize(target.toAbsolutePath()).toString().replace('\\', '/');
    }

    private static Path getDirectory(String... parts) {
        Path directory = RUN_DIRECTORY;
        for (String part : parts) {
            directory = directory.resolve(part);
        }
        try {
            return Files.createDirectories(directory);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not create report directory " + directory, e);
        }
    }
}
