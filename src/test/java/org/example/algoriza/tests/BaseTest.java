package org.example.algoriza.tests;

import org.example.algoriza.core.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    protected static WebDriver driver;
    protected String baseUrl = "https://cartlow.com/uae/en";

    @BeforeSuite
    public void setUpSuite() {
        driver = DriverFactory.getDriver();
        driver.get(baseUrl);
    }

//    @AfterSuite
//    public void tearDownSuite() {
//        if (driver != null) {
//            DriverFactory.quitDriver();
//        }
//    }
}
