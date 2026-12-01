package com.credibanco.pages;

import com.credibanco.config.DriverManager;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {

    private final WebDriverWait wait;
    private final By cartTitle =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV");
    private final By productName =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/titleTV");
    private final By quantity =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/itemsTV");
    private final By checkoutButton =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartBt");
    public CartPage() {
        this.wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(15)
        );
    }
    public boolean isCartDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(cartTitle)
            ).getText().equals("My Cart");
        } catch (Exception e) {
            return false;
        }
    }
    public String getProductName() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productName)
        ).getText();
    }
    public String getQuantity() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(quantity)
        ).getText();
    }
    public void proceedToCheckout() {
        wait.until(
                ExpectedConditions.elementToBeClickable(checkoutButton)
        ).click();
    }
}
