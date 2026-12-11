package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultsPage;

/**
 * TC-001: Verify product search returns relevant results on nopCommerce.
 */
public class ProductSearchTest extends BaseTest {

    @Test(description = "TC-001: Verify product search displays relevant results")
    public void verifyProductSearch() {
        String keyword = ConfigReader.get("search.keyword", "Laptop");
        HomePage homePage = new HomePage(driver);

        SearchResultsPage resultsPage = homePage.searchProduct(keyword);
        Assert.assertTrue(resultsPage.hasResults(), "Search results should not be empty for: " + keyword);
        Assert.assertTrue(
                resultsPage.containsProduct(keyword),
                "Expected at least one result title to contain: " + keyword
        );
    }
}
