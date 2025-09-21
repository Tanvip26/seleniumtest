package com.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.Test;

public class MyTest {

    @Test
    public void openGoogle() {
        System.out.println("Starting ChromeDriver...");

        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();

        // Chrome options - use headless mode if Jenkins runs on server without GUI
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");                // Run Chrome without GUI
        options.addArguments("--no-sandbox");              // Required for some Linux servers
        options.addArguments("--disable-dev-shm-usage");   // Overcome limited resource problems

        // Initialize WebDriver
        WebDriver driver = new ChromeDriver(options);

        // Open Google
        driver.get("https://www.google.com");

        // Print page title to console (to verify test ran)
        System.out.println("Page title: " + driver.getTitle());

        // Quit browser
        driver.quit();
    }
}
