package com.amazon.tests;

import com.amazon.utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base test class.
 * Each test method (in any thread) gets its own browser instance via ThreadLocal DriverManager.
 */
public class BaseTest {

    /**
     * Called before each test method.
     * Triggers driver initialization for the current thread.
     */
    @BeforeMethod
    public void setUp() {
        // Driver is lazily initialized on first getDriver() call.
        // Calling here ensures the browser opens before the test starts.
        DriverManager.getDriver();
    }

    /**
     * Called after each test method.
     * Quits the browser and cleans up the ThreadLocal instance.
     */
    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }

    /**
     * Convenience accessor for the current thread's WebDriver.
     */
    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }
}
