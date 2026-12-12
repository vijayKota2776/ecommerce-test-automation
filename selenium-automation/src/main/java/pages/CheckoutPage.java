package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

/**
 * Page Object representing the nopCommerce one-page checkout workflow.
 */
public class CheckoutPage extends BasePage {

    private static final By BILLING_COUNTRY = By.id("BillingNewAddress_CountryId");
    private static final By BILLING_STATE = By.id("BillingNewAddress_StateProvinceId");
    private static final By BILLING_CITY = By.id("BillingNewAddress_City");
    private static final By BILLING_ADDRESS_1 = By.id("BillingNewAddress_Address1");
    private static final By BILLING_ZIP = By.id("BillingNewAddress_ZipPostalCode");
    private static final By BILLING_PHONE = By.id("BillingNewAddress_PhoneNumber");
    private static final By BILLING_CONTINUE_BUTTON = By.cssSelector("#billing-buttons-container button.new-address-next-step-button");

    private static final By SHIPPING_METHOD_CONTINUE_BUTTON = By.cssSelector("#shipping-method-buttons-container button.shipping-method-next-step-button");
    private static final By PAYMENT_METHOD_CONTINUE_BUTTON = By.cssSelector("#payment-method-buttons-container button.payment-method-next-step-button");
    private static final By PAYMENT_INFO_CONTINUE_BUTTON = By.cssSelector("#payment-info-buttons-container button.payment-info-next-step-button");
    private static final By CONFIRM_ORDER_BUTTON = By.cssSelector("#confirm-order-buttons-container button.confirm-order-next-step-button");

    private static final By ORDER_CONFIRMATION_TITLE = By.cssSelector("div.order-completed .title");
    private static final By ORDER_NUMBER = By.cssSelector("div.order-number strong");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillBillingAddressAndContinue(
            String country,
            String state,
            String city,
            String address1,
            String zipCode,
            String phoneNumber
    ) {
        logger.info("Completing billing address step");
        waitHelper.waitForClickability(BILLING_CONTINUE_BUTTON);
        if (isDisplayed(BILLING_COUNTRY)) {
            new Select(waitHelper.waitForVisibility(BILLING_COUNTRY)).selectByVisibleText(country);
            if (state != null && !state.isBlank()) {
                waitHelper.waitForSelectOption(BILLING_STATE, state);
                new Select(waitHelper.waitForVisibility(BILLING_STATE)).selectByVisibleText(state);
            }
            type(BILLING_CITY, city);
            type(BILLING_ADDRESS_1, address1);
            type(BILLING_ZIP, zipCode);
            type(BILLING_PHONE, phoneNumber);
        }
        click(BILLING_CONTINUE_BUTTON);
    }

    public void continueShippingMethod() {
        logger.info("Completing shipping method step");
        waitHelper.waitForAnyClickable(
                SHIPPING_METHOD_CONTINUE_BUTTON,
                PAYMENT_METHOD_CONTINUE_BUTTON,
                PAYMENT_INFO_CONTINUE_BUTTON
        );
        if (isDisplayed(SHIPPING_METHOD_CONTINUE_BUTTON)) {
            click(SHIPPING_METHOD_CONTINUE_BUTTON);
        } else {
            logger.info("Shipping method step skipped automatically by checkout flow");
        }
    }

    public void continuePaymentMethod() {
        logger.info("Completing payment method step");
        waitHelper.waitForAnyClickable(
                PAYMENT_METHOD_CONTINUE_BUTTON,
                PAYMENT_INFO_CONTINUE_BUTTON
        );
        if (isDisplayed(PAYMENT_METHOD_CONTINUE_BUTTON)) {
            click(PAYMENT_METHOD_CONTINUE_BUTTON);
        } else {
            logger.info("Payment method step skipped automatically by checkout flow");
        }
    }

    public void continuePaymentInfo() {
        logger.info("Completing payment info step");
        click(PAYMENT_INFO_CONTINUE_BUTTON);
    }

    public void confirmOrder() {
        logger.info("Confirming order");
        click(CONFIRM_ORDER_BUTTON);
    }

    public String getOrderConfirmationMessage() {
        return getText(ORDER_CONFIRMATION_TITLE);
    }

    public String getOrderNumber() {
        return getText(ORDER_NUMBER);
    }
}
