package TestProject.TestProject;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;



@CucumberOptions(features="src/test/resources/features/LoginScenario.feature", glue="stepdefinition",
monochrome=true,tags="@smoke",plugin = {"html:target/cucumber.html"})
public class TestNgTestRunner extends AbstractTestNGCucumberTests {
	
}

