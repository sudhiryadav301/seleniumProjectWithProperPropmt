package com.salesforce.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import com.salesforce.utils.DriverManager;
import com.salesforce.utils.WaitUtils;

public class BaseTest {

    protected WebDriver driver;

    @BeforeTest
    public void setUp() {
        try {
            driver = DriverManager.initializeDriver();
            WaitUtils.implicitWait(driver, 10);
        } catch (Exception e) {
            throw new RuntimeException("Setup failed: " + e.getMessage(), e);
        }
    }

    @AfterTest
    public void tearDown() {
        try {
            DriverManager.quitDriver();
        } catch (Exception e) {
            System.err.println("Teardown failed: " + e.getMessage());
        }
    }
}
