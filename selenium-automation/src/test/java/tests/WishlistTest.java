package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.WishlistPage;

/**
 * TC-004: Verify adding a product to the wishlist and confirming it appears on the Wishlist page.
 */
public class WishlistTest extends BaseTest {

    @Test(description = "TC-004: Verify selected product is added to the wishlist")
    public void verifyAddToWishlist() {
        String keyword = ConfigReader.get("cart.product.keyword", "HTC");
        HomePage homePage = new HomePage(driver);

        ProductDetailsPage productPage = searchAndOpenFirstProduct(homePage, keyword);
        String expectedProductName = productPage.getProductName();

        productPage.addToWishlist();
        Assert.assertTrue(
                productPage.getNotificationMessage().contains("wishlist"),
                "Expected wishlist confirmation notification."
        );
        productPage.closeNotification();

        WishlistPage wishlistPage = homePage.goToWishlistPage();
        Assert.assertTrue(
                wishlistPage.isProductInWishlist(expectedProductName),
                "Expected product '" + expectedProductName + "' to appear in wishlist."
        );
    }
}
