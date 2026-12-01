package com.credibanco.utils;

import com.credibanco.config.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    private ScreenshotUtils() {
    }
    public static String takeScreenshot(String testName) {
        try {
            Path screenshotDirectory = Paths.get("screenshots");

            Files.createDirectories(screenshotDirectory);

            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            String fileName = testName + "_" + timestamp + ".png";

            File source = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            Path destination = screenshotDirectory.resolve(fileName);

            Files.copy(source.toPath(), destination);

            return destination.toAbsolutePath().toString();

        } catch (IOException e) {
            throw new RuntimeException(
                    "No fue posible guardar la captura de pantalla.", e
            );
        }
    }
}
