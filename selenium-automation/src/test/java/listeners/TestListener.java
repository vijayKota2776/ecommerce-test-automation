package listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import reports.ExtentReportManager;
import utilities.DriverManager;
import utilities.ScreenshotUtil;

/**
 * TestNG listener for ExtentReports lifecycle, structured logging, and failure screenshots.
 */
public class TestListener implements ITestListener {

    private static final Logger LOGGER = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        LOGGER.info("[START] {}", testName);
        ExtentReportManager.startTest(testName, description != null ? description : "");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LOGGER.info("[PASS] {}", testName);
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.PASS, "Test passed: " + testName);
        }
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Throwable throwable = result.getThrowable();
        LOGGER.error("[FAIL] {} - {}", testName, throwable != null ? throwable.getMessage() : "Unknown error");

        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            if (throwable != null) {
                test.fail(throwable);
            } else {
                test.fail("Test failed: " + testName);
            }

            Object captured = result.getAttribute("screenshotPath");
            String screenshotPath = captured instanceof String path ? path : null;
            if (screenshotPath == null) {
                WebDriver driver = DriverManager.getDriver();
                if (driver != null) {
                    screenshotPath = ScreenshotUtil.captureScreenshot(driver, testName);
                    if (screenshotPath != null) {
                        result.setAttribute("screenshotPath", screenshotPath);
                    }
                }
            }
            if (screenshotPath != null) {
                test.fail("Failure Screenshot",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            }
        }
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LOGGER.warn("[SKIP] {}", testName);
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.SKIP, "Test skipped: " + testName);
        }
        ExtentReportManager.removeTest();
    }

    @Override
    public void onFinish(ITestContext context) {
        LOGGER.info("Flushing ExtentReports for suite: {}", context.getName());
        ExtentReportManager.flushReports();
    }
}
