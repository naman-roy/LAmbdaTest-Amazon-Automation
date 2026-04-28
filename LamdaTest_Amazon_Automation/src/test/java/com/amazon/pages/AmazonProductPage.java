package com.amazon.pages;

import com.amazon.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for Amazon Product Detail Page (PDP).
 * Handles price extraction and Add to Cart actions.
 */
public class AmazonProductPage {

    private final WebDriver driver;

    // --- Price locators in priority order ---
    private final By priceWhole        = By.cssSelector("span.a-price-whole");
    private final By priceFraction     = By.cssSelector("span.a-price-fraction");
    private final By apexPrice         = By.cssSelector("#apex_desktop .a-price .a-offscreen");
    private final By corePriceDisplay  = By.cssSelector("#corePriceDisplay_desktop_feature_div .a-price .a-offscreen");
    private final By anyOffscreenPrice = By.cssSelector(".a-price .a-offscreen");

    // --- Cart locators ---
    private final By addToCartButton   = By.id("add-to-cart-button");
    private final By buyNowButton      = By.id("buy-now-button");
    private final By cartConfirmation  = By.cssSelector(
            "#huc-v2-order-row-confirm-text, #NATC_SMART_WAGON_CONF_MSG_SUCCESS, " +
            "[data-feature-id='add-to-cart-confirmation'], #sw-atc-notification"
    );

    // --- Product title ---
    private final By productTitle      = By.id("productTitle");

    public AmazonProductPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Extracts the product price from the page.
     * Tries multiple locator strategies to handle Amazon's varying page layouts.
     *
     * @return price as a formatted string (e.g., "$999.99") or "Price not found"
     */
    public String getPrice() {
        WaitUtils.sleep(1500);

        // Strategy 1: whole + fraction parts
        try {
            List<WebElement> wholes = driver.findElements(priceWhole);
            List<WebElement> fractions = driver.findElements(priceFraction);
            if (!wholes.isEmpty()) {
                String whole = wholes.get(0).getText().replace(",", "").replace(".", "").trim();
                String fraction = fractions.isEmpty() ? "00" : fractions.get(0).getText().trim();
                if (!whole.isEmpty()) {
                    return "$" + whole + "." + fraction;
                }
            }
        } catch (Exception ignored) {}

        // Strategy 2: apex price block offscreen text
        try {
            WebElement el = driver.findElement(apexPrice);
            String price = el.getAttribute("innerHTML").trim();
            if (!price.isEmpty()) return price;
        } catch (NoSuchElementException ignored) {}

        // Strategy 3: core price display offscreen text
        try {
            WebElement el = driver.findElement(corePriceDisplay);
            String price = el.getAttribute("innerHTML").trim();
            if (!price.isEmpty()) return price;
        } catch (NoSuchElementException ignored) {}

        // Strategy 4: any .a-offscreen price on the page
        try {
            List<WebElement> prices = driver.findElements(anyOffscreenPrice);
            for (WebElement el : prices) {
                String price = el.getAttribute("innerHTML").trim();
                if (price.startsWith("$") && !price.isEmpty()) {
                    return price;
                }
            }
        } catch (Exception ignored) {}

        return "Price not found";
    }

    /**
     * Returns the product title.
     */
    public String getProductTitle() {
        try {
            return WaitUtils.waitForVisible(driver, productTitle).getText().trim();
        } catch (Exception e) {
            return "Title not found";
        }
    }

    /**
     * Clicks "Add to Cart" and waits for cart confirmation.
     * Falls back to JavaScript click if standard click is intercepted.
     *
     * @return this AmazonProductPage for chaining
     */
    public AmazonProductPage addToCart() {
        // Scroll to cart button
        try {
            WebElement btn = WaitUtils.waitForClickable(driver, addToCartButton);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
            WaitUtils.sleep(500);
            btn.click();
        } catch (Exception e) {
            // Fallback: JS click
            try {
                WebElement btn = driver.findElement(addToCartButton);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
            } catch (Exception ex) {
                throw new RuntimeException("Could not click Add to Cart button: " + ex.getMessage(), ex);
            }
        }

        // Wait for cart confirmation (best effort — don't fail test if not found)
        try {
            WaitUtils.waitForVisible(driver, cartConfirmation);
        } catch (Exception e) {
            System.out.println("[WARN] Cart confirmation element not detected, but add-to-cart was clicked.");
        }

        return this;
    }

    /**
     * Returns the current page URL.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
