
package com.travelgo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    protected WebDriver driver;

    // Open browser
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        System.out.println("Browser opened successfully");
    }

    // Open TravelGo website
    public void openWebsite() {

        driver.get("http://127.0.0.1:5500/index.html");

        System.out.println("TravelGo website opened successfully");
    }

    // Close browser
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully");
        }
    }
}
