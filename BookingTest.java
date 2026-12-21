package com.travelgo;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingTest extends BaseTest {

    @Test
    public void verifyBooking() {

        try {

            // Open browser
            setUp();

            // Open Booking page
            driver.get("http://127.0.0.1:5500/booking.html");

            // Verify page title
            String title = driver.getTitle();

            System.out.println("Page Title: " + title);

            Assert.assertEquals(title, "TravelGo - Booking",
                    "Booking Page Title Verification Failed!");

            System.out.println("Booking Page Test Passed!");

            // Enter customer details
            driver.findElement(By.id("customerName"))
                    .sendKeys("Sneha Patil");

            driver.findElement(By.id("customerEmail"))
                    .sendKeys("sneha@gmail.com");

            driver.findElement(By.id("customerPhone"))
                    .sendKeys("4586321478");

            // Select destination
            Select destination = new Select(
                    driver.findElement(By.id("destination")));

            destination.selectByVisibleText("Goa");

            // Enter travel date
            driver.findElement(By.id("travelDate"))
                    .sendKeys("25-12-2026");

            // Select number of travellers
            Select travellers = new Select(
                    driver.findElement(By.id("travellers")));

            travellers.selectByValue("2");

            System.out.println("Travellers selected successfully!");

            // Click Confirm Booking
            driver.findElement(By.id("confirmBooking")).click();

            System.out.println("Booking form submitted.");

            System.out.println("Booking Test Passed!");

        } finally {

            // Close browser
            tearDown();

        }
    }
}