package com.amazon.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Thread-safe WebDriver manager using ThreadLocal.
 * Each parallel thread gets its own isolated browser instance.
 */
public class DriverManager {

    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    private DriverManager() {
        // Utility class - no instantiation
    }

    /**
     * Initializes and returns a ChromeDriver for the current thread.
     * If a driver already exists for this thread, it is returned as-is.
     */
    public static WebDriver getDriver() {
        if (driverThread.get() == null) {
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--incognito");
            options.addArguments("--disable-blink-features=AutomationControlled");


            // Remove "controlled by automation" banner
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            options.setExperimentalOption("useAutomationExtension", false);

            WebDriver driver = new ChromeDriver(options);
            driverThread.set(driver);
        }
        return driverThread.get();
    }

    /**
     * Quits the driver for the current thread and removes it from ThreadLocal.
     * Must be called in @AfterMethod to prevent browser leaks.
     */
    public static void quitDriver() {
        WebDriver driver = driverThread.get();
        if (driver != null) {
            driver.quit();
            driverThread.remove();
        }
    }
}
