package com.testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Feature/Allsenario.feature",
    glue = "com.stepDefination",
    //tags="@Smoke @Regression",
   monochrome = true,
    dryRun = false
)

public class FeatureRunner {

}
