package com.credibanco.pages;

import com.credibanco.config.DriverManager;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PaymentPage {

    private final WebDriverWait wait;

    private final By cardNameField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET");
    private final By cardNumberField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/cardNumberET");
    private final By expirationField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/expirationDateET");
    private final By securityCodeField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/securityCodeET");
    private final By billingAddressCheckbox =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/billingAddressCB");
    private final By reviewOrderButton =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn");
    public PaymentPage() {
        this.wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(15)
        );
    }
    public void enterPaymentInformation(
            String cardName,
            String cardNumber,
            String expiration,
            String securityCode
    ) {
        enterText(cardNameField, cardName);
        enterText(cardNumberField, cardNumber);
        enterText(expirationField, expiration);
        enterText(securityCodeField, securityCode);
    }

    private void enterText(By locator, String value) {

        var driver = DriverManager.getDriver();

        String resourceId = locator.toString()
                .substring(locator.toString().lastIndexOf("/") + 1);

        String fullResourceId =
                "com.saucelabs.mydemoapp.android:id/" + resourceId;

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().resourceId(" +
                                "\"com.saucelabs.mydemoapp.android:id/checkoutSV\"))" +
                                ".scrollIntoView(new UiSelector().resourceId(\"" +
                                fullResourceId + "\"))"
                )
        );

        var field = wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );

        field.click();
        field.clear();
        field.sendKeys(value);

        try {
            ((io.appium.java_client.android.AndroidDriver) driver).hideKeyboard();
        } catch (Exception ignored) {
            // El teclado ya estaba oculto.
        }
    }

    public void selectSameBillingAddress() {

        var driver = DriverManager.getDriver();

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().resourceId(" +
                                "\"com.saucelabs.mydemoapp.android:id/checkoutSV\"))" +
                                ".scrollIntoView(new UiSelector().resourceId(" +
                                "\"com.saucelabs.mydemoapp.android:id/billingAddressCB\"))"
                )
        );

        var checkbox = wait.until(
                ExpectedConditions.elementToBeClickable(billingAddressCheckbox)
        );

        String checked = checkbox.getAttribute("checked");

        if (!"true".equalsIgnoreCase(checked)) {
            checkbox.click();
        }

        wait.until(driverActual ->
                "true".equalsIgnoreCase(
                        driverActual.findElement(billingAddressCheckbox)
                                .getAttribute("checked")
                )
        );
    }

    public void reviewOrder() {

        var driver = DriverManager.getDriver();

        try {
            ((io.appium.java_client.android.AndroidDriver) driver).hideKeyboard();
        } catch (Exception ignored) {
            // El teclado ya estaba oculto.
        }

        var button = wait.until(
                ExpectedConditions.elementToBeClickable(reviewOrderButton)
        );

        button.click();
    }
    public void placeOrder() {

        var button = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn")
                )
        );

        button.click();
    }
    public void continueShopping() {

        By continueShoppingButton =
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/shoopingBt");

        wait.until(
                ExpectedConditions.elementToBeClickable(continueShoppingButton)
        ).click();
    }
}
