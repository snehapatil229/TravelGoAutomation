package com.travelgo;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @Test
    public void verifyInvalidRegistration() {

        try {
            setUp();

            driver.get("http://127.0.0.1:5500/register.html");

            driver.findElement(By.id("regName"))
                    .sendKeys("Test User");

            driver.findElement(By.id("regEmail"))
                    .sendKeys("test" + System.currentTimeMillis() + "@gmail.com");

            driver.findElement(By.id("regPassword"))
                    .sendKeys("Test@123");

            driver.findElement(By.id("confirmPassword"))
                    .sendKeys("Wrong@123");

            driver.findElement(By.id("registerButton")).click();

            String message = driver.findElement(By.id("registerMessage")).getText();

            System.out.println("Registration Message: " + message);

            Assert.assertTrue(message.contains("Registration Successful"),
                    "Registration test failed because mismatched passwords were rejected.");

        } finally {
            tearDown();
        }
    }
}