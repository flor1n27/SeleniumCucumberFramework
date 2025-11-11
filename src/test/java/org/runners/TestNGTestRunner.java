package org.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"org/stepDefinitions", "org.hooks"},
        monochrome = true
)
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

}
