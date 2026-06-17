package com.saucedemo.utils;

import com.saucedemo.config.DriverManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private static final Logger log = LoggerFactory.getLogger(Hooks.class);

    private ScenarioContext context = new ScenarioContext();

    @Before(order = 0)
    public void setUpDriver(Scenario scenario) {
        log.info("Starting scenario: {}");
        DriverManager.configure();
    }

    @After(order = 0)
    public void tearDown(Scenario scenario) {
        context.clear();
        DriverManager.quit();
    }
}