package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object representing the nopCommerce customer login page.
 */
public class LoginPage extends BasePage {

    private static final By EMAIL_INPUT = By.id("Email");
    private static final By PASSWORD_INPUT = By.id("Password");
    private static final By REMEMBER_ME_CHECKBOX = By.id("RememberMe");
    private static final By LOGIN_BUTTON = By.cssSelector("button.login-button");
    private static final By ERROR_MESSAGE = By.cssSelector("div.message-error");
    private static final By LOGIN_OUTCOME = By.cssSelector("a.ico-logout, div.message-error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public HomePage login(String email, String password) {
        return login(email, password, false);
    }

    public HomePage login(String email, String password, boolean rememberMe) {
        logger.info("Logging in as {}", email);
        type(EMAIL_INPUT, email);
        type(PASSWORD_INPUT, password);
        if (rememberMe) {
            click(REMEMBER_ME_CHECKBOX);
        }
        click(LOGIN_BUTTON);
        waitHelper.waitForVisibility(LOGIN_OUTCOME);
        return new HomePage(driver);
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }
}
