package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object representing the nopCommerce home page and shared top navigation header.
 */
public class HomePage extends BasePage {

    private static final By REGISTER_LINK = By.cssSelector("a.ico-register");
    private static final By LOGIN_LINK = By.cssSelector("a.ico-login");
    private static final By LOGOUT_LINK = By.cssSelector("a.ico-logout");
    private static final By WISHLIST_LINK = By.cssSelector("a.ico-wishlist");
    private static final By CART_LINK = By.cssSelector("a.ico-cart");
    private static final By WISHLIST_QTY = By.cssSelector("span.wishlist-qty");
    private static final By CART_QTY = By.cssSelector("span.cart-qty");
    private static final By SEARCH_INPUT = By.id("small-searchterms");
    private static final By SEARCH_BUTTON = By.cssSelector("button.search-box-button");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage goToRegisterPage() {
        logger.info("Navigating to Register page");
        click(REGISTER_LINK);
        return new RegisterPage(driver);
    }

    public LoginPage goToLoginPage() {
        logger.info("Navigating to Login page");
        click(LOGIN_LINK);
        return new LoginPage(driver);
    }

    public WishlistPage goToWishlistPage() {
        logger.info("Navigating to Wishlist page");
        click(WISHLIST_LINK);
        return new WishlistPage(driver);
    }

    public CartPage goToCartPage() {
        logger.info("Navigating to Shopping Cart page");
        click(CART_LINK);
        return new CartPage(driver);
    }

    public SearchResultsPage searchProduct(String keyword) {
        logger.info("Searching for product: {}", keyword);
        type(SEARCH_INPUT, keyword);
        click(SEARCH_BUTTON);
        return new SearchResultsPage(driver);
    }

    public boolean isUserLoggedIn() {
        return isDisplayed(LOGOUT_LINK);
    }

    public void logoutIfLoggedIn() {
        if (isUserLoggedIn()) {
            logger.info("Logging out current user");
            click(LOGOUT_LINK);
            waitHelper.waitForVisibility(LOGIN_LINK);
        }
    }

    public String getWishlistQuantity() {
        return getText(WISHLIST_QTY);
    }

    public String getCartQuantity() {
        return getText(CART_QTY);
    }
}
