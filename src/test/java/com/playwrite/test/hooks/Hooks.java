package com.playwrite.test.hooks;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import com.playwrite.test.context.ScenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.util.HashMap;
import java.util.Map;

public class Hooks {

    private final ScenarioContext scenarioContext;

    public Hooks(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Before
    public void setup() {
        Playwright playwright = Playwright.create();
        APIRequest apiRequest  = playwright.request();
        Map<String,String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer gorest_trHKZk49a1mfQ65giGKZuCsR404VTcJeYAuAaRpxqed0P1BtL");
        APIRequestContext apiRequestContext = apiRequest.
                newContext(new APIRequest.NewContextOptions().
                        setBaseURL("https://gorest.co.in").
                        setExtraHTTPHeaders(headers));
        scenarioContext.setPlaywright(playwright);
        scenarioContext.setApiRequestContext(apiRequestContext);
//        scenarioContext.setAuthToken("Bearer gorest_trHKZk49a1mfQ65giGKZuCsR404VTcJeYAuAaRpxqed0P1BtL");
    }

    @After
    public void teardown() {
        if (scenarioContext.getApiRequestContext() != null) {
            scenarioContext.getApiRequestContext().dispose();
        }
        if (scenarioContext.getPlaywright() != null) {
            scenarioContext.getPlaywright().close();
        }
        System.out.println("Playwright resources closed");
    }
}
