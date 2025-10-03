package com.steps;

import com.UI.UIDriver;
import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;

public class CukeHooks {

    @Before("@Sanity")
    public void beforeScenario(Scenario scenario)
    {
        System.out.println("Before Scenario");
    }

    @After()
    public void afterScenario(Scenario scenario) {
        System.out.println("After Scenario");
        UIDriver uiDriver = UIDriver.getUIDriver();
        //if (scenario.isFailed()) {
           // byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
           // scenario.attach(screenshot, "image/png", scenario.getName());
        //}
        uiDriver.quit();
    }
}
