package org.runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;


@CucumberOptions(features = "src/test/resources/org/featuresfile",
        glue = {"org.stepDefinition"},
        plugin = {"pretty", "html:target/cucumber-report", "json:target/cucumber.json"},
        monochrome = false,
        publish = false,
        dryRun = true)

public class testRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
