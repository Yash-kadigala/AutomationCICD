package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/Cucumber",          // your feature files
        glue = {"stepdefinationfile"},                // matches your package name
        monochrome = true,
        tags = "@Regression",
        plugin = {"pretty", "html:target/cucumber.html"}

)
public class TestNgTestRunner extends AbstractTestNGCucumberTests {
}