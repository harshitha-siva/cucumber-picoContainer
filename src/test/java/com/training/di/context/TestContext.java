package com.training.di.context;

import com.training.di.managers.PageObjectManager;
import org.openqa.selenium.WebDriver;

/**
 * TestContext acts as a shared container for WebDriver, PageObjectManager, and ScenarioContext.
 * <p>
 * With PicoContainer (cucumber-picocontainer), a single instance of this class is created per scenario
 * and injected into all step definition classes that declare it in their constructor.
 */
public class TestContext {

    private WebDriver driver;
    private final ScenarioContext scenarioContext;
    private PageObjectManager pageObjectManager;

    /**
     * PicoContainer creates this object via the no-args constructor
     * and injects the same instance across all step classes in a scenario.
     */
    public TestContext() {
        this.scenarioContext = new ScenarioContext();
    }

    /**
     * Returns the initialized WebDriver.
     *
     * @return active WebDriver instance
     * @throws IllegalStateException if the driver has not been initialized yet
     */
    public WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("Driver is not initialized. Check Hooks @Before.");
        }
        return driver;
    }

    /**
     * Sets the WebDriver instance and initializes the PageObjectManager.
     *
     * @param driver the WebDriver to use for the scenario
     */
    public void setDriver(WebDriver driver) {
        this.driver = driver;
        // Initialize PageObjectManager once the driver is set
        this.pageObjectManager = new PageObjectManager(driver);
    }

    /**
     * Provides access to the per-scenario key-value storage.
     *
     * @return ScenarioContext instance
     */
    public ScenarioContext getScenarioContext() {
        return scenarioContext;
    }

    /**
     * Returns the PageObjectManager associated with the current driver.
     *
     * @return PageObjectManager
     * @throws IllegalStateException if PageObjectManager (or driver) is not initialized
     */
    public PageObjectManager getPageObjectManager() {
        if (pageObjectManager == null) {
            throw new IllegalStateException("PageObjectManager is not initialized. Driver may be null.");
        }
        return pageObjectManager;
    }
}
