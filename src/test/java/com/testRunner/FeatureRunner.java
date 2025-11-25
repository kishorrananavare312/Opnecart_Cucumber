package com.testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Feature/Allsenario.feature",
    glue = {"com.stepDefination","com.Hooks"},
    //tags="@Smoke @Regression",
   monochrome = true,
    dryRun = false,
    plugin = {
            "pretty",
            "html:target/cucumber-report.html",
            "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        }
)

public class FeatureRunner {

}
