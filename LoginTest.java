package com.travelgo;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyInvalidLogin() {

        try {
            setUp();

            driver.get("http://127.0.0.1:5500/login.html");

            driver.findElement(By.id("loginEmail"))
                    .sendKeys("wronguser@gmail.com");

            driver.findElement(By.id("loginPassword"))
                    .sendKeys("Wrong@123");

            driver.findElement(By.id("loginButton")).click();

            String message = driver.findElement(By.id("loginMessage")).getText();

            System.out.println("Login Message: " + message);

            Assert.assertTrue(message.contains("Login Successful"),
                    "Login test failed because invalid credentials were rejected.");

        } finally {
            tearDown();
        }
    }
}