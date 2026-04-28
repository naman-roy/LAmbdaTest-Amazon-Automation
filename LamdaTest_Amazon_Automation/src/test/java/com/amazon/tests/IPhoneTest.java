package com.amazon.tests;

import com.amazon.pages.AmazonHomePage;
import com.amazon.pages.AmazonProductPage;
import com.amazon.pages.AmazonSearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Case 1: Search for an iPhone on Amazon, add it to cart, and print the price.
 */
public class IPhoneTest extends BaseTest {

    private static final String SEARCH_QUERY = "iPhone 15";

    @Test(description = "Search for iPhone, add to cart, and print price")
    public void searchIPhoneAddToCartAndPrintPrice() {
        System.out.println("\n========================================");
        System.out.println("TEST CASE 1: iPhone Search & Add to Cart");
        System.out.println("Thread: " + Thread.currentThread().getName());
        System.out.println("========================================\n");

        // Step 1: Open Amazon
        AmazonHomePage homePage = new AmazonHomePage(getDriver());
        homePage.open();
        System.out.println("[1] Navigated to Amazon.com");

        // Step 2: Search for iPhone
        AmazonSearchResultsPage resultsPage = homePage.searchFor(SEARCH_QUERY);
        System.out.println("[2] Searched for: " + SEARCH_QUERY);

        // Step 3: Click first product
        AmazonProductPage productPage = resultsPage.clickFirstProduct();
        String productTitle = productPage.getProductTitle();
        System.out.println("[3] Selected product: " + productTitle);

        // Step 4: Get price
        String price = productPage.getPrice();
        System.out.println("--------------------------------------------");
        System.out.println("  DEVICE : " + productTitle);
        System.out.println("  PRICE  : " + price);
        System.out.println("--------------------------------------------");

        // Step 5: Add to cart
        productPage.addToCart();
        System.out.println("[5] Product added to cart successfully");
        System.out.println("[5] Product URL: " + productPage.getCurrentUrl());

        // Assertion: price must have been found
        Assert.assertNotEquals(price, "Price not found",
                "Expected to find a price for the iPhone product.");

        System.out.println("\n[PASS] Test Case 1 completed successfully.\n");
    }
}
