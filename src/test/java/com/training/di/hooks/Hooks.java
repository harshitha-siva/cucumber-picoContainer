package com.training.di.hooks;

import java.time.Duration;

import com.training.di.context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Hooks class where WebDriver is initialized before each scenario
 * and closed after each scenario. PicoContainer injects
 * a shared TestContext instance per scenario.
 */
public class Hooks {

    private final TestContext testContext;

    /**
     * PicoContainer injects the SAME TestContext instance
     * into all step classes and hooks within one scenario.
     */
    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    /**
     * Executed before each scenario.
     * Initializes ChromeDriver and stores it inside TestContext.
     */
    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        // Selenium Manager will auto-install and manage ChromeDriver
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Store driver in shared TestContext
        testContext.setDriver(driver);
    }

    /**
     * Executed after each scenario.
     * Ensures driver quits safely.
     */
    @After
    public void tearDown() {
        if (testContext != null) {
            try {
                testContext.getDriver().quit();
            } catch (Exception ignored) {
                // Prevent cleanup failures from breaking execution
            }
        }
    }
}