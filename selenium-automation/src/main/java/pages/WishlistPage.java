package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object representing the nopCommerce Wishlist page.
 */
public class WishlistPage extends BasePage {

    private static final By WISHLIST_PRODUCT_NAMES = By.cssSelector("table.cart tbody td.product a.product-name");
    private static final By NO_DATA_MESSAGE = By.cssSelector("div.no-data");

    public WishlistPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getWishlistProductNames() {
        List<WebElement> items = waitHelper.waitForAllVisible(WISHLIST_PRODUCT_NAMES);
        return items.stream()
                .map(el -> el.getText().trim())
                .toList();
    }

    public boolean isProductInWishlist(String expectedProductName) {
        return getWishlistProductNames().stream()
                .anyMatch(name -> name.equalsIgnoreCase(expectedProductName));
    }

    public boolean isEmpty() {
        return isDisplayed(NO_DATA_MESSAGE);
    }
}
