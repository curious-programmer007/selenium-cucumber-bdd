package com.example.framework.hooks;

import com.example.framework.base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {

    // Optional: Make driver available to steps
    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @Before
    public void setUp() {
        // Initialize ChromeDriver before each scenario
        DriverFactory.initDriver();
        driver.set(DriverFactory.getDriver());
        System.out.println("WebDriver initialized for scenario.");
    }

    @After
    public void tearDown() {
        // Quit driver after each scenario
        if (DriverFactory.getDriver() != null) {
            DriverFactory.quitDriver();
            System.out.println("WebDriver closed for scenario.");
        }
    }

    // Optional helper to access driver in step definitions
    public static WebDriver getDriver() {
        return driver.get();
    }
}