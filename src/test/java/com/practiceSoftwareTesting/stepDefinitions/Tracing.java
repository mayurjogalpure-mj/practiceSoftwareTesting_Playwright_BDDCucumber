package com.practiceSoftwareTesting.stepDefinitions;

import com.practiceSoftwareTesting.base.BrowserCreationFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.nio.file.Paths;

public class Tracing {
    @Before
    public void setUpTracing() {
        BrowserCreationFactory.getBrowserContext().tracing().start(
                new com.microsoft.playwright.Tracing.StartOptions()
                        .setScreenshots(true)
                        .setSnapshots(true)
                        .setSources(true));
    }

    @After
    public void recordTracing(Scenario scenario) {
        String traceName = scenario.getName().replace(" ", "-");
        BrowserCreationFactory.getBrowserContext().tracing().stop(
                new com.microsoft.playwright.Tracing.StopOptions()
                        .setPath(Paths.get("target/traces/trace-" + traceName + ".zip")));
    }
}
