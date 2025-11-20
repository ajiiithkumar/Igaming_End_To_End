package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "src/test/resources/Features",
        glue = {"StepDefinitions"},
        plugin = {"pretty", "json:target/cucumber-reports/cucumber1.json"},
        monochrome = true,
        tags = "@tag1" // Specify the tag for this test class
)

public class Tag1Test extends AbstractTestNGCucumberTests  {


}
