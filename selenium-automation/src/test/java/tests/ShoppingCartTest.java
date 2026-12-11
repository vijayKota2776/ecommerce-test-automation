package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductDetailsPage;

/**
 * TC-005: Verify adding a product to the shopping cart and confirming it appears on the Cart page.
 */
public class ShoppingCartTest extends BaseTest {

    @Test(description = "TC-005: Verify selected product is added to the shopping cart")
    public void verifyAddToShoppingCart() {
        String keyword = ConfigReader.get("cart.product.keyword", "HTC");
        HomePage homePage = new HomePage(driver);

        ProductDetailsPage productPage = searchAndOpenFirstProduct(homePage, keyword);
        String expectedProductName = productPage.getProductName();

        productPage.addToCart();
        Assert.assertTrue(
                productPage.getNotificationMessage().contains("shopping cart"),
                "Expected shopping cart confirmation notification."
        );
        productPage.closeNotification();

        CartPage cartPage = homePage.goToCartPage();
        Assert.assertTrue(
                cartPage.isProductInCart(expectedProductName),
                "Expected product '" + expectedProductName + "' to appear in shopping cart."
        );
    }
}
