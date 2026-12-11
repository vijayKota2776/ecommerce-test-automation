package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object representing the nopCommerce Shopping Cart page.
 */
public class CartPage extends BasePage {

    private static final By CART_PRODUCT_NAMES = By.cssSelector("table.cart tbody td.product a.product-name");
    private static final By TERMS_OF_SERVICE_CHECKBOX = By.id("termsofservice");
    private static final By CHECKOUT_BUTTON = By.id("checkout");
    private static final By NO_DATA_MESSAGE = By.cssSelector("div.no-data");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getCartProductNames() {
        List<WebElement> items = waitHelper.waitForAllVisible(CART_PRODUCT_NAMES);
        return items.stream()
                .map(el -> el.getText().trim())
                .toList();
    }

    public boolean isProductInCart(String expectedProductName) {
        return getCartProductNames().stream()
                .anyMatch(name -> name.equalsIgnoreCase(expectedProductName));
    }

    public void acceptTermsOfService() {
        WebElement checkbox = waitHelper.waitForClickability(TERMS_OF_SERVICE_CHECKBOX);
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public CheckoutPage proceedToCheckout() {
        logger.info("Accepting terms and proceeding to checkout");
        acceptTermsOfService();
        click(CHECKOUT_BUTTON);
        return new CheckoutPage(driver);
    }

    public boolean isEmpty() {
        return isDisplayed(NO_DATA_MESSAGE);
    }
}
