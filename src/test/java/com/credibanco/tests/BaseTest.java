package com.credibanco.tests;

import com.credibanco.config.DriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    @BeforeMethod
    public void setUp() {
        System.out.println("Iniciando prueba automatizada...");
        DriverManager.initializeDriver();
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        System.out.println("Finalizando prueba automatizada...");
        DriverManager.quitDriver();
    }
}
