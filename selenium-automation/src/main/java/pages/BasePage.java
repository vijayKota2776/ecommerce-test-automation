package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitHelper;

/**
 * Base class for all Page Objects, providing shared driver, explicit waits, and element actions.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WaitHelper waitHelper;
    protected final Logger logger;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
        this.logger = LogManager.getLogger(getClass());
        PageFactory.initElements(driver, this);
    }

    protected void click(By locator) {
        waitHelper.waitForClickability(locator).click();
    }

    protected void click(WebElement element) {
        waitHelper.waitForClickability(element).click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitHelper.waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void type(WebElement element, String text) {
        WebElement visible = waitHelper.waitForVisibility(element);
        visible.clear();
        visible.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitHelper.waitForVisibility(locator).getText().trim();
    }

    protected String getText(WebElement element) {
        return waitHelper.waitForVisibility(element).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitHelper.waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
