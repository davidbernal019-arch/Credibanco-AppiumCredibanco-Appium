package com.credibanco.pages;

import com.credibanco.config.DriverManager;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private final WebDriverWait wait;
    private final By usernameField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET");
    private final By passwordField =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET");
    private final By loginButton =
            AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginBtn");
    public LoginPage() {
        this.wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(15)
        );
    }
    public void enterUsername(String username) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameField)
        ).sendKeys(username);
    }
    public void enterPassword(String password) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordField)
        ).sendKeys(password);
    }
    public void clickLogin() {
        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
