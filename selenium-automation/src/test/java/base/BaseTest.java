package base;

import config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utilities.DriverManager;

/**
 * Base class for TestNG test classes managing per-test WebDriver setup and teardown.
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
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
