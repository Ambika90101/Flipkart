package com.Testrunner;


import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import com.hooks.Hookspara;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
		features = "C:\\Users\\sachi\\eclipse-workspace\\FlipkartEndtoend\\src\\test\\resources\\features\\searchfunctionality.feature",
		glue = {"com.stefdefination","com.hooks"},
		//tags="@tc006",
		tags="@NonParallelSafe",
		plugin = {
				"pretty",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
		},
		monochrome = true
		
		)


public class runner extends AbstractTestNGCucumberTests{
	@Parameters("browser")
	@BeforeTest(alwaysRun =true)
	public void setBrowser(String browser) {
		Hookspara.setBrowser(browser);
		System.out.println("Browser set to: " + browser);
	}
@Override
@DataProvider(parallel = false)
public Object[][] scenarios(){
	return super.scenarios();
}

}
