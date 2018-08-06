package runner;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)

@CucumberOptions(
        format = {"pretty","html:target/cucumber-custom-report","json:target/cucumber.json"},
        tags = {"@positive,@negative"},
        features = {"Features"},
        glue = {"Features", "steps"},
        monochrome = true
)

public class RunTests {
    @BeforeClass
    public static void setup() {
        System.setProperty("targetEnvironment", "sandbox");
    }
}
