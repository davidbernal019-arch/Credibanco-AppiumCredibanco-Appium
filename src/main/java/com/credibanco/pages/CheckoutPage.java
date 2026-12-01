package com.credibanco.pages;

import com.credibanco.config.DriverManager;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import io.appium.java_client.android.AndroidDriver;
public class CheckoutPage {

    private final WebDriverWait wait;

    private final By usernameField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET");

    private final By passwordField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET");

    private final By loginButton =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginBtn");

    private final By fullNameField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/fullNameET");
    private final By addressField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/address1ET");
    private final By cityField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/cityET");
    private final By zipCodeField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/zipET");
    private final By stateField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/stateET");
    private final By countryField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/countryET");
    private final By paymentButton =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn");
    public CheckoutPage() {
        this.wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(15)
        );
    }
    public void login() {

        var driver = DriverManager.getDriver();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameField)
        ).sendKeys("bod@example.com");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordField)
        ).sendKeys("10203040");

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().resourceId(" +
                                "\"com.saucelabs.mydemoapp.android:id/loginBtn\"))"
                )
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }
    public boolean isShippingFormDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(fullNameField)
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public void enterShippingInformation(
            String fullName,
            String address,
            String city,
            String zipCode,
            String state,
            String country
    ) {
        enterText(fullNameField, fullName);
        enterText(addressField, address);
        enterText(cityField, city);
        enterText(zipCodeField, zipCode);
        enterText(stateField, state);
        enterText(countryField, country);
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
            ((AndroidDriver) driver).hideKeyboard();
        } catch (Exception ignored) {
            // El teclado ya estaba oculto.
        }
    }
    public void continueToPayment() {

        var driver = DriverManager.getDriver();

        By paymentButton =
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn");

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().resourceId(" +
                                "\"com.saucelabs.mydemoapp.android:id/checkoutSV\"))" +
                                ".scrollIntoView(new UiSelector().resourceId(" +
                                "\"com.saucelabs.mydemoapp.android:id/paymentBtn\"))"
                )
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(paymentButton)
        ).click();
    }
}
