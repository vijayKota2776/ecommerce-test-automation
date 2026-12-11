package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.ProductDetailsPage;

/**
 * TC-006: Verify end-to-end checkout process for a registered customer on nopCommerce.
 */
public class CheckoutTest extends BaseTest {

    @Test(description = "TC-006: Verify customer can complete the checkout process")
    public void verifyCheckoutProcess() {
        String email = generateUniqueEmail();
        String password = ConfigReader.get("default.password", "Test@1234");
        String keyword = ConfigReader.get("cart.product.keyword", "HTC");

        HomePage homePage = new HomePage(driver);
        homePage = registerFreshCustomer(homePage, email, password);

        ProductDetailsPage productPage = searchAndOpenFirstProduct(homePage, keyword);
        productPage.addToCart();
        productPage.closeNotification();

        CartPage cartPage = homePage.goToCartPage();
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();

        checkoutPage.fillBillingAddressAndContinue(
                "United States of America",
                "California",
                "San Jose",
                "123 Market Street",
                "95113",
                "4085550100"
        );
        checkoutPage.continueShippingMethod();
        checkoutPage.continuePaymentMethod();
        checkoutPage.continuePaymentInfo();
        checkoutPage.confirmOrder();

        String confirmation = checkoutPage.getOrderConfirmationMessage();
        Assert.assertTrue(
                confirmation.contains("Your order has been successfully processed!"),
                "Expected order confirmation message, but got: " + confirmation
        );
        Assert.assertFalse(checkoutPage.getOrderNumber().isBlank(), "Expected a generated order number.");
    }
}
