package com.hooks;

import java.io.IOException;

import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class hooks extends Library{
	seleniumreusable se;

	public static Scenario scenario;
	@Before
	public void test(Scenario cucumberscenario) throws IOException {
		scenario=cucumberscenario;
		launchapplication();
		
	}
	@After
	public void cleanup(Scenario scenario) {
		se=new seleniumreusable(driver);
		se.attachscreenshot(scenario);
		se.closeapp();
	}
	
}
