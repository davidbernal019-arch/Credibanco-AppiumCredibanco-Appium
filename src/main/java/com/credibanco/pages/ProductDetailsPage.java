package com.credibanco.pages;

import com.credibanco.config.DriverManager;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.util.Collections;
public class ProductDetailsPage {

    private final WebDriverWait wait;
    private final By productTitle =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV");
    private final By productImage =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/productIV");
    private final By increaseQuantityButton =
            AppiumBy.accessibilityId("Increase item quantity");
    private final By addToCartButton =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartBt");
    private final By cartButton =
            AppiumBy.accessibilityId("View cart");
    public ProductDetailsPage() {
        this.wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(15)
        );
    }
    public boolean isProductDetailsDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(productImage)
            ).isDisplayed();
        } catch (Exception e) {
            System.out.println("ERROR validando detalle: " + e.getMessage());
            e.printStackTrace();

            System.out.println("JERARQUIA ACTUAL: " +
                    DriverManager.getDriver().getPageSource());

            return false;
        }
    }
    public void increaseQuantity() {

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                360, 1050
        ));

        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(600),
                PointerInput.Origin.viewport(),
                360, 400
        ));

        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        DriverManager.getDriver().perform(Collections.singletonList(swipe));

        wait.until(
                ExpectedConditions.elementToBeClickable(increaseQuantityButton)
        ).click();
    }
    public void addProductToCart() {
        wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton)
        ).click();
    }
    public void openCart() {
        wait.until(
                ExpectedConditions.elementToBeClickable(cartButton)
        ).click();
    }
}
