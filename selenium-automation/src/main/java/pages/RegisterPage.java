package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object representing the nopCommerce customer registration page.
 */
public class RegisterPage extends BasePage {

    private static final By GENDER_MALE = By.id("gender-male");
    private static final By GENDER_FEMALE = By.id("gender-female");
    private static final By FIRST_NAME_INPUT = By.id("FirstName");
    private static final By LAST_NAME_INPUT = By.id("LastName");
    private static final By EMAIL_INPUT = By.id("Email");
    private static final By PASSWORD_INPUT = By.id("Password");
    private static final By CONFIRM_PASSWORD_INPUT = By.id("ConfirmPassword");
    private static final By REGISTER_BUTTON = By.id("register-button");
    private static final By REGISTRATION_RESULT = By.cssSelector("div.result");
    private static final By CONTINUE_BUTTON = By.cssSelector("a.register-continue-button");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void selectGender(String gender) {
        if ("female".equalsIgnoreCase(gender)) {
            click(GENDER_FEMALE);
        } else {
            click(GENDER_MALE);
        }
    }

    public void registerUser(String gender, String firstName, String lastName, String email, String password) {
        logger.info("Registering user with email: {}", email);
        selectGender(gender);
        type(FIRST_NAME_INPUT, firstName);
        type(LAST_NAME_INPUT, lastName);
        type(EMAIL_INPUT, email);
        type(PASSWORD_INPUT, password);
        type(CONFIRM_PASSWORD_INPUT, password);
        click(REGISTER_BUTTON);
    }

    public String getRegistrationResultMessage() {
        return getText(REGISTRATION_RESULT);
    }

    public HomePage clickContinue() {
        click(CONTINUE_BUTTON);
        return new HomePage(driver);
    }
}
