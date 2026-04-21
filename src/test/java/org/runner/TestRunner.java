package org.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "C:\\Users\\Admin\\eclipse-workspace\\MavenCucumber\\src\\test\\resources\\FeatureFile",
    glue = "org.StepDefinition",
    monochrome = false,
    dryRun = false,
    plugin = {"pretty"}
    
)
public class TestRunner {
}


