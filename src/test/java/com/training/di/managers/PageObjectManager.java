package com.training.di.managers;

import com.training.di.pages.JsAlertsPage;
import org.openqa.selenium.WebDriver;

/**
 * PageObjectManager is responsible for creating and managing Page Object instances.
 * It ensures that each Page Object is lazily initialized only once per scenario.
 */
public class PageObjectManager {

    private final WebDriver driver;
    private JsAlertsPage jsAlertsPage;

    /**
     * Constructor that receives the WebDriver from TestContext.
     *
     * @param driver the WebDriver instance for the scenario
     */
    public PageObjectManager(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Returns the JsAlertsPage object, creating it lazily if needed.
     *
     * @return JsAlertsPage instance
     */
    public JsAlertsPage getJsAlertsPage() {
        if (jsAlertsPage == null) {
            jsAlertsPage = new JsAlertsPage(driver);
        }
        return jsAlertsPage;
    }
}