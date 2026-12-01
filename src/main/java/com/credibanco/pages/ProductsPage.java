package com.credibanco.pages;

import org.openqa.selenium.interactions.PointerInput;
import com.credibanco.config.DriverManager;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ProductsPage {

    private final WebDriverWait wait;
    private final By productsTitle =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV");
    private final By productImages =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/productIV");
    private final By cartButton =
            AppiumBy.accessibilityId("View cart");
    public ProductsPage() {
        this.wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(15)
        );
    }
    public boolean isProductsScreenDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(productsTitle)
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public void selectFirstProduct() {
        List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(productImages)
        );

        WebElement firstProduct = products.get(0);

        wait.until(
                ExpectedConditions.elementToBeClickable(firstProduct)
        ).click();
    }
    public void openCart() {
        wait.until(
                ExpectedConditions.elementToBeClickable(cartButton)
        ).click();
    }
}
