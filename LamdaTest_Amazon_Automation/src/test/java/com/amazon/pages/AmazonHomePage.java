package com.amazon.pages;

import com.amazon.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Amazon Home Page.
 * Handles navigation and search bar interactions.
 */
public class AmazonHomePage {

    private final WebDriver driver;

    // Locators
    private final By searchBox      = By.id("twotabsearchtextbox");
    private final By searchButton   = By.id("nav-search-submit-button");
    private final By dismissOverlay = By.cssSelector("span.nav-close-icon, button.nav-close-btn");

    public AmazonHomePage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Navigates to Amazon homepage and waits for it to load.
     */
    public AmazonHomePage open() {
        driver.get("https://www.amazon.com");
        WaitUtils.waitForPageLoad(driver);
        WaitUtils.sleep(1500); // brief pause for dynamic elements
        return this;
    }

    /**
     * Types a search query and submits it.
     *
     * @param query the search term (e.g., "iPhone 15", "Samsung Galaxy S24")
     * @return AmazonSearchResultsPage
     */
    public AmazonSearchResultsPage searchFor(String query) {
        WebElement box = WaitUtils.waitForClickable(driver, searchBox);
        box.clear();
        box.sendKeys(query);
        box.sendKeys(Keys.RETURN);
        WaitUtils.waitForPageLoad(driver);
        WaitUtils.sleep(3000); // mimic human pause
        return new AmazonSearchResultsPage(driver);
    }
}
