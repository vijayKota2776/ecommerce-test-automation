package utilities;

import config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures browser screenshots for failed tests and saves them to the configured screenshots directory.
 */
public final class ScreenshotUtil {

    private static final Logger LOGGER = LogManager.getLogger(ScreenshotUtil.class);
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtil() {
    }

    /**
     * Captures a PNG screenshot for the given test name and returns its absolute path, or null on failure.
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        if (!(driver instanceof TakesScreenshot takesScreenshot)) {
            LOGGER.warn("WebDriver does not support screenshots for test: {}", testName);
            return null;
        }

        String sanitizedName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");
        String fileName = sanitizedName + "_" + LocalDateTime.now().format(TIMESTAMP_FORMAT) + ".png";
        Path screenshotsDir = Paths.get(ConfigReader.get("screenshots.dir", "screenshots"));
        Path reportsDir = Paths.get(ConfigReader.get("reports.dir", "reports"));

        try {
            Files.createDirectories(screenshotsDir);
            Path source = takesScreenshot.getScreenshotAs(OutputType.FILE).toPath();
            Path destination = screenshotsDir.resolve(fileName);
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            LOGGER.info("Saved failure screenshot: {}", destination.toAbsolutePath());

            Path relativePath = reportsDir.toAbsolutePath().normalize()
                    .relativize(destination.toAbsolutePath().normalize());
            return relativePath.toString().replace('\\', '/');
        } catch (IOException e) {
            LOGGER.error("Failed to save screenshot for test {}: {}", testName, e.getMessage());
            return null;
        }
    }
}
