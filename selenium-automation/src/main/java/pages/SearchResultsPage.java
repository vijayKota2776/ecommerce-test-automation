package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object representing the nopCommerce product search results page.
 */
public class SearchResultsPage extends BasePage {

    private static final By PRODUCT_ITEMS = By.cssSelector(".product-item");
    private static final By PRODUCT_TITLES = By.cssSelector(".product-item h2.product-title a");
    private static final By NO_RESULT_MESSAGE = By.cssSelector("div.no-result");
    private static final By SEARCH_OUTCOME = By.cssSelector(".product-item, div.no-result");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasResults() {
        waitHelper.waitForVisibility(SEARCH_OUTCOME);
        return !driver.findElements(PRODUCT_ITEMS).isEmpty();
    }

    public List<String> getProductTitles() {
        List<WebElement> titleElements = waitHelper.waitForAllVisible(PRODUCT_TITLES);
        return titleElements.stream()
                .map(el -> el.getText().trim())
                .toList();
    }

    public boolean containsProduct(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return getProductTitles().stream()
                .anyMatch(title -> title.toLowerCase().contains(lowerKeyword));
    }

    public ProductDetailsPage openFirstProduct() {
        List<WebElement> titleElements = waitHelper.waitForAllVisible(PRODUCT_TITLES);
        if (titleElements.isEmpty()) {
            throw new IllegalStateException("No search results available to open.");
        }
        String productTitle = titleElements.get(0).getText().trim();
        logger.info("Opening product details for: {}", productTitle);
        click(titleElements.get(0));
        return new ProductDetailsPage(driver);
    }

    public String getNoResultMessage() {
        return getText(NO_RESULT_MESSAGE);
    }
}
