package com.amazon.tests;

import com.amazon.pages.AmazonHomePage;
import com.amazon.pages.AmazonProductPage;
import com.amazon.pages.AmazonSearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Case 2: Search for a Samsung Galaxy device on Amazon, add it to cart, and print the price.
 */
public class GalaxyTest extends BaseTest {

    private static final String SEARCH_QUERY = "Samsung Galaxy S24";

    @Test(description = "Search for Samsung Galaxy, add to cart, and print price")
    public void searchGalaxyAddToCartAndPrintPrice() {
        System.out.println("\n============================================");
        System.out.println("TEST CASE 2: Galaxy Search & Add to Cart");
        System.out.println("Thread: " + Thread.currentThread().getName());
        System.out.println("============================================\n");

        // Step 1: Open Amazon
        AmazonHomePage homePage = new AmazonHomePage(getDriver());
        homePage.open();
        System.out.println("[1] Navigated to Amazon.com");

        // Step 2: Search for Galaxy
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
                "Expected to find a price for the Samsung Galaxy product.");

        System.out.println("\n[PASS] Test Case 2 completed successfully.\n");
    }
}
