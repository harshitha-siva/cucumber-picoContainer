package com.training.di.pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object representing the JavaScript Alerts page from:
 * https://theinternet.herokuapp.com/javascript_alerts
 */
public class JsAlertsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Page URL (The Internet app)
    private static final String PAGE_URL =
            "https://the-internet.herokuapp.com/javascript_alerts";

    // Locators
    private final By jsPromptButton =
            By.xpath("//button[text()='Click for JS Prompt']");
    private final By resultMessage = By.id("result");

    /**
     * Constructor initializes the driver and WebDriverWait.
     *
     * @param driver active WebDriver instance
     */
    public JsAlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Opens the JavaScript Alerts page.
     */
    public void open() {
        driver.get(PAGE_URL);
    }

    /**
     * Clicks the "Click for JS Prompt" button.
     */
    public void clickJsPromptButton() {
        wait.until(ExpectedConditions.elementToBeClickable(jsPromptButton)).click();
    }

    /**
     * Enters text into the JavaScript Prompt and accepts it.
     *
     * @param text text to type inside the JS prompt input box
     */
    public void enterTextInPromptAndAccept(String text) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
    }

    /**
     * Fetches the result text displayed after interacting with the JS prompt.
     *
     * @return result text trimmed of whitespace
     */
    public String getResultText() {
        WebElement result =
                wait.until(ExpectedConditions.visibilityOfElementLocated(resultMessage));
        return result.getText().trim();
    }
}