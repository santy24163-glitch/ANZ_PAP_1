package RunnerClass;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features = "src/test/resources/FeatureFile", glue = {"StepDefinition", "Hooks"},
        monochrome = true,tags = "@scenario1",plugin = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
"pretty", "html:test-output/HTML report/ report.html"})
public class RunnerClass extends AbstractTestNGCucumberTests {
}
