package com.credibanco.tests;

import com.credibanco.utils.ScreenshotUtils;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        String testName = result.getMethod().getMethodName();
        System.out.println("La prueba falló: " + testName);

        try {
            String screenshotPath =
                    ScreenshotUtils.takeScreenshot(testName);
            System.out.println(
                    "Captura guardada en: " + screenshotPath
            );

        } catch (Exception e) {
            System.err.println(
                    "No se pudo tomar la captura: " + e.getMessage()
            );
        }
    }
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println(
                "Prueba exitosa: " + result.getMethod().getMethodName()
        );
    }
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println(
                "Prueba omitida: " + result.getMethod().getMethodName()
        );
    }
}
