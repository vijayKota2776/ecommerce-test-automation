package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object representing an individual nopCommerce product details page.
 */
public class ProductDetailsPage extends BasePage {

    private static final By PRODUCT_NAME = By.cssSelector("div.product-name h1");
    private static final By ADD_TO_WISHLIST_BUTTON = By.cssSelector("#product-details-form button[id^='add-to-wishlist-button-']");
    private static final By ADD_TO_CART_BUTTON = By.cssSelector("#product-details-form button[id^='add-to-cart-button-']");
    private static final By BAR_NOTIFICATION_CONTENT = By.cssSelector("div.bar-notification p.content");
    private static final By BAR_NOTIFICATION_CLOSE = By.cssSelector("div.bar-notification span.close");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(PRODUCT_NAME);
    }

    public void addToWishlist() {
        logger.info("Adding product '{}' to wishlist", getProductName());
        click(ADD_TO_WISHLIST_BUTTON);
        waitHelper.waitForVisibility(BAR_NOTIFICATION_CONTENT);
    }

    public void addToCart() {
        logger.info("Adding product '{}' to shopping cart", getProductName());
        click(ADD_TO_CART_BUTTON);
        waitHelper.waitForVisibility(BAR_NOTIFICATION_CONTENT);
    }

    public String getNotificationMessage() {
        return getText(BAR_NOTIFICATION_CONTENT);
    }

    public void closeNotification() {
        if (isDisplayed(BAR_NOTIFICATION_CLOSE)) {
            click(BAR_NOTIFICATION_CLOSE);
            waitHelper.waitForInvisibility(BAR_NOTIFICATION_CONTENT);
        }
    }
}
