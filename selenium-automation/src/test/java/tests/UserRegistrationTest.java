package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;

/**
 * TC-002: Verify new customer account registration on nopCommerce.
 */
public class UserRegistrationTest extends BaseTest {

    @Test(description = "TC-002: Verify new user registration succeeds with unique email")
    public void verifyUserRegistration() {
        String email = generateUniqueEmail();
        String password = ConfigReader.get("default.password", "Test@1234");

        HomePage homePage = new HomePage(driver);
        RegisterPage registerPage = homePage.goToRegisterPage();
        registerPage.registerUser("male", "Vijay", "Tester", email, password);

        String message = registerPage.getRegistrationResultMessage();
        Assert.assertTrue(
                message.contains("Your registration completed"),
                "Unexpected registration confirmation message: " + message
        );
    }
}
