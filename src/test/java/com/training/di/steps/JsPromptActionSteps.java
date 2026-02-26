package com.training.di.steps;

import com.training.di.context.ContextKeys;
import com.training.di.context.TestContext;
import com.training.di.pages.JsAlertsPage;
import io.cucumber.java.en.When;

/**
 * Step definitions for interacting with the JavaScript Prompt.
 * Uses PicoContainer for constructor-based dependency injection.
 */
public class JsPromptActionSteps {

    private final TestContext testContext;
    private final JsAlertsPage jsAlertsPage;

    /**
     * Constructor where PicoContainer injects the shared TestContext.
     *
     * @param testContext Scenario-level context shared across step classes
     */
    public JsPromptActionSteps(TestContext testContext) {
        this.testContext = testContext;
        this.jsAlertsPage = testContext.getPageObjectManager().getJsAlertsPage();
    }

    /**
     * Enters text into the JavaScript Prompt and accepts it.
     * Also saves the entered text into ScenarioContext so that
     * validation steps in another class can access it.
     *
     * @param inputText text entered in the JS prompt
     */
    @When("I enter {string} in the JS Prompt and accept it")
    public void i_enter_in_the_js_prompt_and_accept_it(String inputText) {

        // Store the entered text in Scenario Context for later verification
        testContext.getScenarioContext().set(
                ContextKeys.PROMPT_INPUT_TEXT,
                inputText
        );

        // Perform UI interactions
        jsAlertsPage.clickJsPromptButton();
        jsAlertsPage.enterTextInPromptAndAccept(inputText);
    }
}