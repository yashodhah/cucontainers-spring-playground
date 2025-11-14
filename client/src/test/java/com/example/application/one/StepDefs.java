package com.example.application.one;

import com.example.state.ScenarioStateService;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.Scenario;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.Assert.assertEquals;

public class StepDefs {

    @Autowired
    private ScenarioStateService stateService;

    private String scenarioName;

    @Before(order = 0)
    public void init(Scenario scenario) {
        this.scenarioName = scenario.getName();
        // per-scenario isolation
        stateService.clear(scenarioName);
    }

    @Given("scenario status is {string}")
    public void scenario_status_is(String status) {
        stateService.recordStatus(scenarioName, status);
    }

    @And("scenario status is updated to {string}")
    public void scenario_status_is_updated_to(String status) {
        stateService.recordStatus(scenarioName, status);
    }

    @Then("scenario count is {int}")
    public void scenario_count_is(int expected) {
        long count = stateService.count(scenarioName);
        assertEquals("Unexpected scenario state count", expected, count);
    }
}
