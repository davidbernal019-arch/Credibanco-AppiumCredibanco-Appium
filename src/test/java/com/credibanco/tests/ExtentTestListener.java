package com.credibanco.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.credibanco.utils.ExtentReportManager;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {

    private static final ExtentReports extent =
            ExtentReportManager.getInstance();
    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();
    @Override public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(
                result.getMethod().getMethodName()
        );
        test.set(extentTest);
    }
    @Override public void onTestSuccess(ITestResult result) {
        test.get().pass("La prueba finalizó correctamente.");
    }
    @Override public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
    }
    @Override public void onTestSkipped(ITestResult result) {
        test.get().skip("La prueba fue omitida.");
    }
    @Override public void onFinish(
            org.testng.ITestContext context
    ) {
        extent.flush();
        test.remove();
    }
}
