package com.travelgo;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactTest extends BaseTest {

    @Test
    public void verifyContactForm() {

        try {

            // Open browser
            setUp();

            // Open Contact page
            driver.get("http://127.0.0.1:5500/contact.html");

            // Verify page title
            String title = driver.getTitle();

            System.out.println("Page Title: " + title);

            Assert.assertEquals(title, "Contact Us - TravelGo",
                    "Contact Page Title Verification Failed!");

            System.out.println("Contact Page Test Passed!");

            // Enter contact details
            driver.findElement(By.id("contactName"))
                    .sendKeys("Sneha Patil");

            driver.findElement(By.id("contactEmail"))
                    .sendKeys("sneha@gmail.com");

            driver.findElement(By.id("contactSubject"))
                    .sendKeys("Travel Enquiry");

            driver.findElement(By.id("contactMessage"))
                    .sendKeys("I want information about Goa tour packages.");

            // Click Send Message
            driver.findElement(By.id("sendMessage")).click();

            // Get confirmation message
            String message = driver.findElement(By.id("contactResponse"))
                    .getText();

            System.out.println("Contact Message: " + message);

            // Verify confirmation message
            Assert.assertTrue(message.contains("submitted successfully"),
                    "Contact Form Submission Failed!");

            System.out.println("Contact Test Passed!");

        } finally {

            // Close browser
            tearDown();

        }
    }
}