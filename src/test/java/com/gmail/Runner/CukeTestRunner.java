package com.gmail.Runner;

import cucumber.api.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
//import org.junit.runner.RunWith;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
        plugins = {"pretty", "html:target/cucumber-reports/reports1.html", "json:target/cucumber/cucumber.json"},
        features = {"src/test/java/resources/features/"},
        glue = {"com.gmail.steps"},
        tags = {"@gmail"},
        dryRun = true,
        monochrome = true)
//tags={"@SmokeTest", "~@RegressionTest"}
public class CukeTestRunner extends AbstractTestNGCucumberTests {
}
