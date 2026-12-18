package com.playwrite.test.stepdefinitions;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIResponse;
import com.playwrite.test.base.BaseTest;
import com.playwrite.test.context.ScenarioContext;
import com.playwrite.test.responseDto.GetUserResponseDto;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.junit.jupiter.api.Assertions.*;

public class GetUserSteps extends BaseTest {
    private final ScenarioContext scenarioContext;

    public GetUserSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Given("I have the auth token")
    public void iHaveTheAuthToken() {
        System.out.println("TODO if required");
    }

    @When("I fetch the users")
    public void iFetchTheUsers() {
        APIResponse response = scenarioContext.getApiRequestContext().get("/public/v3/users");
        scenarioContext.setResponse(response);
    }

    @Then("I should get list of all users")
    public void iShouldGetListOfAllUsers() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        System.out.println("RESPONSE: " + scenarioContext.getResponse().text());
        GetUserResponseDto user = objectMapper.readValue(scenarioContext.getResponse().text(), GetUserResponseDto.class);
        assertTrue(!user.getUsers().isEmpty());
    }

    @And("response code should be {string}")
    public void responseCodeShouldBe(String expectedStatusCode) {
        assertEquals(Integer.parseInt(expectedStatusCode), scenarioContext.getResponse().status());
    }
}
