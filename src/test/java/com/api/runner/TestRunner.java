package com.api.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/features", glue = "com.api.stepdefinitions", plugin = { "pretty",
                "html:target/cucumber-report.html" })
public class TestRunner extends AbstractTestNGCucumberTests {
}