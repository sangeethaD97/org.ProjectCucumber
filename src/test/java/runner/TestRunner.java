package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
	    features = "src/test/resources/Feature", // feature file path
	    glue = {"Stepdefinition","hooks"},     // step definition package
	    monochrome = true,
	    dryRun = false,
	    plugin = {"html:target\\index.html","json:target\\report.json"})

public class TestRunner {
	

}
