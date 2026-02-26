package com.training.di.steps;

import com.training.di.context.TestContext;
import com.training.di.pages.JsAlertsPage;
import io.cucumber.java.en.Given;

/**
 * Step definitions related to navigation actions.
 * PicoContainer injects a shared TestContext per scenario.
 */
public class NavigationSteps {

    private final JsAlertsPage jsAlertsPage;

    /**
     * Constructor injection via PicoContainer.
     * Retrieves the JsAlertsPage instance from PageObjectManager.
     *
     * @param testContext shared scenario-level context object
     */
    public NavigationSteps(TestContext testContext) {
        this.jsAlertsPage = testContext.getPageObjectManager().getJsAlertsPage();
    }

    /**
     * Opens the JavaScript Alerts page from "The Internet" app.
     */
    @Given("I open the JavaScript Alerts page")
    public void i_open_the_javascript_alerts_page() {
        jsAlertsPage.open();
    }
}