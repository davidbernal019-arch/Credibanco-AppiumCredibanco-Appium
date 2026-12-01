package com.credibanco.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ExtentReportManager {

    private static ExtentReports extent;
    private ExtentReportManager() {
    }
    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            try {
                Path reportDirectory = Paths.get("reports");
                Files.createDirectories(reportDirectory);
                String reportPath = reportDirectory
                        .resolve("extent-report.html")
                        .toString();
                ExtentSparkReporter sparkReporter =
                        new ExtentSparkReporter(reportPath);
                sparkReporter.config().setDocumentTitle(
                        "Credibanco - Automation Test Report"
                );
                sparkReporter.config().setReportName(
                        "Android Appium Automation Results"
                );
                extent = new ExtentReports();
                extent.attachReporter(sparkReporter);
                extent.setSystemInfo("Project", "Credibanco Appium Automation");
                extent.setSystemInfo("Platform", "Android");
                extent.setSystemInfo("Automation Tool", "Appium 2");
            } catch (Exception e) {
                throw new RuntimeException(
                        "No fue posible inicializar el reporte HTML.", e
                );
            }
        }
        return extent;
    }
}
