package utilities;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Reusable explicit wait helpers backed by configured timeout values.
 */
public class WaitHelper {

    private final WebDriverWait wait;

    public WaitHelper(WebDriver driver) {
        this(driver, ConfigReader.getInt("explicit.wait.seconds"));
    }

    public WaitHelper(WebDriver driver, int timeoutSeconds) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public List<WebElement> waitForAllVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public WebElement waitForClickability(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForClickability(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public boolean waitForUrlContains(String urlFragment) {
        return wait.until(ExpectedConditions.urlContains(urlFragment));
    }

    public boolean waitForTextPresent(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public boolean waitForInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Waits until any element matching one of the provided locators is visible and enabled.
     */
    public WebElement waitForAnyClickable(By... locators) {
        return wait.ignoring(StaleElementReferenceException.class).until(driver -> {
            for (By locator : locators) {
                for (WebElement el : driver.findElements(locator)) {
                    if (el.isDisplayed() && el.isEnabled()) {
                        return el;
                    }
                }
            }
            return null;
        });
    }

    /**
     * Waits for an asynchronously populated select dropdown to contain an option with the given text.
     */
    public boolean waitForSelectOption(By selectLocator, String visibleText) {
        return wait.ignoring(StaleElementReferenceException.class).until(driver -> {
            List<WebElement> options = new Select(driver.findElement(selectLocator)).getOptions();
            return options.stream().anyMatch(opt -> visibleText.equals(opt.getText().trim()));
        });
    }
}
