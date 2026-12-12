package base;

import config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.RegisterPage;
import pages.SearchResultsPage;
import utilities.DriverManager;
import utilities.ScreenshotUtil;

import java.util.UUID;

/**
 * Base class for TestNG test classes managing per-test WebDriver setup, teardown, and shared flows.
 */
public abstract class BaseTest {

    protected final Logger logger = LogManager.getLogger(getClass());
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverManager.initDriver();
        String baseUrl = ConfigReader.getBaseUrl();
        logger.info("Navigating to {}", baseUrl);
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result != null
                && result.getStatus() == ITestResult.FAILURE
                && result.getAttribute("screenshotPath") == null
                && driver != null) {
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName());
            if (screenshotPath != null) {
                result.setAttribute("screenshotPath", screenshotPath);
            }
        }
        DriverManager.quitDriver();
    }

    protected String generateUniqueEmail() {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        return "testuser_" + System.currentTimeMillis() + "_" + suffix + "@example.com";
    }

    protected HomePage registerFreshCustomer(HomePage homePage, String email, String password) {
        RegisterPage registerPage = homePage.goToRegisterPage();
        registerPage.registerUser("male", "Vijay", "Tester", email, password);
        String resultMessage = registerPage.getRegistrationResultMessage();
        Assert.assertTrue(
                resultMessage.contains("Your registration completed"),
                "Expected registration confirmation message, but got: " + resultMessage
        );
        return registerPage.clickContinue();
    }

    protected ProductDetailsPage searchAndOpenFirstProduct(HomePage homePage, String keyword) {
        SearchResultsPage resultsPage = homePage.searchProduct(keyword);
        Assert.assertTrue(resultsPage.hasResults(), "Expected search results for keyword: " + keyword);
        return resultsPage.openFirstProduct();
    }
}

