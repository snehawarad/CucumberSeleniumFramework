package MyRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src/test/resources/Features",
		glue = {"stepDefinitions"},

		plugin = {
				"pretty",
				"html:target/cucumber-report.html",
				"json:target/cucumber.json",
				"junit:target/cucumber.xml"
		},

		monochrome = true,
		publish = true   // ✅ optional: generates online report
)
public class TestRunner {
}