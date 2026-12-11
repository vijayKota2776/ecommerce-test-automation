package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

/**
 * TC-003: Verify registered customer login on nopCommerce.
 */
public class UserLoginTest extends BaseTest {

    @Test(description = "TC-003: Verify registered user can log in successfully")
    public void verifyUserLogin() {
        String email = generateUniqueEmail();
        String password = ConfigReader.get("default.password", "Test@1234");

        HomePage homePage = new HomePage(driver);
        homePage = registerFreshCustomer(homePage, email, password);
        homePage.logoutIfLoggedIn();

        LoginPage loginPage = homePage.goToLoginPage();
        HomePage loggedInHome = loginPage.login(email, password);

        Assert.assertTrue(loggedInHome.isUserLoggedIn(), "Expected user to be logged in (Log out link visible).");
    }
}
