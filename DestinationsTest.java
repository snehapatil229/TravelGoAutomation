package com.travelgo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class DestinationsTest extends BaseTest {

    @Test
    public void verifyDestinationsPage() {

        try {

            // Open browser
            setUp();

            // Open Destinations page
            driver.get("http://127.0.0.1:5500/destinations.html");

            // Verify page title
            String title = driver.getTitle();

            System.out.println("Page Title: " + title);

            Assert.assertEquals(title, "TravelGo - Destinations",
                    "Destinations Page Title Verification Failed!");

            System.out.println("Destinations Page Test Passed!");

            // Find all destination cards
            List<WebElement> cards =
                    driver.findElements(By.className("destination-card"));

            System.out.println("Total Destinations: " + cards.size());

            // Verify destination count
            Assert.assertEquals(cards.size(), 3,
                    "Destination Count Verification Failed!");

            System.out.println("Destination Count Test Passed!");

            // Display destination names and prices
            for (WebElement card : cards) {

                String name = card.findElement(By.tagName("h3")).getText();

                String price = card.findElement(By.tagName("h4")).getText();

                System.out.println("Destination: " + name);
                System.out.println("Price: " + price);
            }

            // Verify Book Now buttons
            List<WebElement> buttons =
                    driver.findElements(By.className("destination-btn"));

            System.out.println("Total Book Now Buttons: " + buttons.size());

            Assert.assertEquals(buttons.size(), 3,
                    "Book Now Button Count Verification Failed!");

            System.out.println("Book Now Button Test Passed!");

        } finally {

            // Close browser
            tearDown();

        }
    }
}