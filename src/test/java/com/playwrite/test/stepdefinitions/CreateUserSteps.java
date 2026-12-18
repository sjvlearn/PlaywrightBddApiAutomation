package com.playwrite.test.stepdefinitions;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import com.playwrite.test.context.ScenarioContext;
import com.playwrite.test.requestDto.CreateUseRequestDto;
import com.playwrite.test.responseDto.CreateUserFailureResponseDto;
import com.playwrite.test.responseDto.GetUserResponseDto;
import com.playwrite.test.responseDto.UserV3;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CreateUserSteps {

    private final ScenarioContext scenarioContext;

    private String email;
    private String name;

    public CreateUserSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @When("I create the user with username {string} and email {string} with unique timestamp prefixed in the email")
    public void i_create_the_user_with_username_and_email_with_unique_timestamp_prefixed_in_the_email(String name, String email) throws JsonProcessingException {
        this.email = System.currentTimeMillis() + email;
        this.name = name;
        CreateUseRequestDto createUseRequestDto = new CreateUseRequestDto(name, this.email);

        APIResponse response = scenarioContext.getApiRequestContext().post("https://gorest.co.in/public/v3/users", RequestOptions.create().
//                setHeader("Authorization", scenarioContext.getAuthToken())
                setHeader("Content-Type", "application/json").
                setData(createUseRequestDto));
        System.out.println("RESPONSE :: " + response.text());
        assertEquals(201, response.status());
        scenarioContext.setResponse(response);
    }

    @Then("I should get success response code as {int}")
    public void i_should_get_success_response_code_as(Integer statusCode) {
        assertEquals(statusCode, scenarioContext.getResponse().status());
    }

    @Then("I should see my user in the getuser list")
    public void i_should_see_my_user_in_the_getuser_list() throws JsonProcessingException {

        APIResponse response = scenarioContext.getResponse();
        ObjectMapper mapper = new ObjectMapper();
        GetUserResponseDto getUserResponseDto = mapper.readValue(response.text(), GetUserResponseDto.class);
        System.out.println("Get User RESPONSE :: " + getUserResponseDto);
        boolean isUserPresent = false;
        for (UserV3 user : getUserResponseDto.getUsers()) {
            if (user.getEmail().equals(this.email) && user.getName().equals(this.name)) {
                isUserPresent = true;
                break;
            }
        }
        assertTrue(isUserPresent, "User is not present in the getuser list");
    }

    @Given("I have user with name {string} and email {string} with unique timestamp prefixed in the email")
    public void i_have_user_with_name_and_email_with_unique_timestamp_prefixed_in_the_email(String name, String email) throws JsonProcessingException {
        i_create_the_user_with_username_and_email_with_unique_timestamp_prefixed_in_the_email(name, email);
    }

    @When("I try to create a user with same email")
    public void i_try_to_create_a_user_with_same_email() {
        CreateUseRequestDto createUseRequestDto = new CreateUseRequestDto(this.name, this.email);

        APIResponse response = scenarioContext.getApiRequestContext().post("https://gorest.co.in/public/v3/users", RequestOptions.create().
        setHeader("Content-Type", "application/json").
                setData(createUseRequestDto));
        System.out.println("RESPONSE :: " + response.text());
        assertEquals(409, response.status());
        scenarioContext.setResponse(response);
    }

    @Then("I should get failure response code as {int}")
    public void i_should_get_failure_response_code_as(Integer statusCode) {
        APIResponse response = scenarioContext.getResponse();
        assertEquals(statusCode, response.status());
    }
    @Then("I should see code as {string}")
    public void i_should_see_code_as(String code) throws JsonProcessingException {
        APIResponse response = scenarioContext.getResponse();
        ObjectMapper mapper = new ObjectMapper();
        CreateUserFailureResponseDto createUserFailureResponseDto = mapper.readValue(response.text(), CreateUserFailureResponseDto.class);
        assertEquals(code, createUserFailureResponseDto.getCode());
    }

    @Then("I should see param {string} vaule as {string}")
    public void i_should_see_param_vaule_as(String detail, String detailParamValue) throws JsonProcessingException {
        APIResponse response = scenarioContext.getResponse();
        ObjectMapper mapper = new ObjectMapper();
        CreateUserFailureResponseDto createUserFailureResponseDto = mapper.readValue(response.text(), CreateUserFailureResponseDto.class);
        assertEquals(detailParamValue, createUserFailureResponseDto.getDetail());
    }

    @When("I create user with following details")
    public void i_create_user_with_following_details(DataTable dataTable) throws JsonProcessingException {
        List<Map<String, String>> userDetails = dataTable.asMaps(String.class, String.class);
        i_create_the_user_with_username_and_email_with_unique_timestamp_prefixed_in_the_email(userDetails.get(0).get("name"), userDetails.get(0).get("email"));
        System.out.println("Email :: " + this.email);
        System.out.println("Name :: " + this.name);
    }
}
