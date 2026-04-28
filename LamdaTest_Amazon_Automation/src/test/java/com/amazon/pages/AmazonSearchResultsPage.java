package com.amazon.pages;

import com.amazon.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for Amazon Search Results Page.
 * Handles selecting the first eligible product from search results.
 */
public class AmazonSearchResultsPage {

    private final WebDriver driver;

    // Locators — targets sponsored + organic product cards
    private final By productLinks = By.cssSelector(
            "div[data-component-type='s-search-result'] h2 a.a-link-normal"
    );

    public AmazonSearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Clicks the first product result and returns the Product Detail Page.
     * Scrolls into view before clicking to avoid interception issues.
     */
    public AmazonProductPage clickFirstProduct() {
        WaitUtils.sleep(2000); // allow results to render fully

        List<WebElement> products = driver.findElements(productLinks);

        if (products.isEmpty()) {
            throw new RuntimeException(
                    "No products found on search results page. URL: " + driver.getCurrentUrl()
            );
        }

        WebElement firstProduct = products.get(0);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstProduct);
        WaitUtils.sleep(500);
        firstProduct.click();

        WaitUtils.waitForPageLoad(driver);
        return new AmazonProductPage(driver);
    }
}