package com.credibanco.config;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static AppiumDriver driver;
    private DriverManager() {
    }
    public static void initializeDriver() {

        if (driver != null) {
            return;
        }
        UiAutomator2Options options = new UiAutomator2Options();
        options.setUiautomator2ServerInstallTimeout(Duration.ofSeconds(120));
        options.setIgnoreHiddenApiPolicyError(true);
        options.setDisableWindowAnimation(true);
        options.setSkipUnlock(true);

        options.setPlatformName(
                ConfigReader.getProperty("platform.name", "Android")
        );
        options.setAutomationName(
                ConfigReader.getProperty("automation.name", "UiAutomator2")
        );
        options.setDeviceName(
                ConfigReader.getProperty("device.name", "Android Device")
        );
        options.setUdid(
                System.getProperty(
                        "udid",
                        ConfigReader.getProperty("udid", "")
                )
        );
        options.setAppPackage(
                ConfigReader.getProperty("app.package")
        );
        options.setAppActivity(
                ConfigReader.getProperty("app.activity")
        );

        options.setNoReset(false);
        options.setNewCommandTimeout(
                Duration.ofSeconds(
                        Long.parseLong(
                                ConfigReader.getProperty("new.command.timeout", "120")
                        )
                )
        );
        try {
            URL appiumServer = URI.create(
                    ConfigReader.getProperty(
                            "appium.url",
                            "http://127.0.0.1:4723"
                    )
            ).toURL();

            driver = new AndroidDriver(appiumServer, options);
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            System.out.println("Driver de Appium inicializado correctamente.");

        } catch (Exception e) {
            driver = null;
            throw new RuntimeException(
                    "No fue posible inicializar el driver de Appium.", e
            );
        }
    }
    public static AppiumDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException(
                    "El driver no está inicializado. Ejecuta initializeDriver()."
            );
        }
        return driver;
    }
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
