
package com.travelgo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePage() {

        try {

            // Open Chrome browser
            setUp();

            // Open TravelGo website
            openWebsite();

            // Get actual page title
            String title = driver.getTitle();

            // Print actual page title
            System.out.println("Actual Page Title: " + title);

            // Verify home page title
            Assert.assertEquals(title, "TravelGo - Home",
                    "Home Page Title Verification Failed!");

            System.out.println("Home Page Test Passed!");

        } finally {

            // Close browser
            tearDown();

        }
    }
}