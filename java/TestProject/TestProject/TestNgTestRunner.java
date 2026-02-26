package TestProject.TestProject;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;



@CucumberOptions(features="src/main/java/BDD", glue="stepdefinition")
public class TestNgTestRunner extends AbstractTestNGCucumberTests {
	
}

