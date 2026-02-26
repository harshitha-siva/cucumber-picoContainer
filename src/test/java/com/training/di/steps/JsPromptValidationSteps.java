package com.training.di.steps;

import com.training.di.context.ContextKeys;
import com.training.di.context.TestContext;
import com.training.di.pages.JsAlertsPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * Step definitions responsible for validating the result
 * shown after interacting with the JavaScript prompt.
 */
public class JsPromptValidationSteps {

    private final TestContext testContext;
    private final JsAlertsPage jsAlertsPage;

    /**
     * PicoContainer injects the same TestContext instance
     * across all step classes in a single scenario.
     *
     * @param testContext shared scenario-level context
     */
    public JsPromptValidationSteps(TestContext testContext) {
        this.testContext = testContext;
        this.jsAlertsPage = testContext.getPageObjectManager().getJsAlertsPage();
    }

    /**
     * Validates that the text displayed in the result message
     * matches the text previously entered in the JS prompt.
     */
    @Then("I should see the same text in the result message")
    public void i_should_see_the_same_text_in_the_result_message() {

        // Retrieve value stored earlier in ScenarioContext
        String enteredText = (String) testContext
                .getScenarioContext()
                .get(ContextKeys.PROMPT_INPUT_TEXT);

        // Expected result shown on the UI
        String expectedResult = "You entered: " + enteredText;

        // Actual result from the page
        String actualResult = jsAlertsPage.getResultText();

        // Validation
        Assert.assertEquals(
                actualResult,
                expectedResult,
                "Prompt result message does not match the text stored in ScenarioContext."
        );
    }
}