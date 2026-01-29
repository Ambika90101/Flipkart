package com.hooks;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;

import com.Baseclass.DriverFactory;
import com.Reusabilityfunctions.seleniumreusable;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hookspara {
	private static ThreadLocal<String> threadBrowser = new ThreadLocal<>();
	public static void setBrowser(String browser) {
		threadBrowser.set(browser);
		
	}
	@Before
	public void setUp() {
		String browser = threadBrowser.get();
		if(browser==null) browser ="chrome";
		System.out.println("Launching browser: "+ browser);
		DriverFactory.initDriver(browser);
		if(browser.equalsIgnoreCase("chrome")) {
			DriverFactory.getdDriver().manage().window().setSize(new Dimension(800,600));
			DriverFactory.getdDriver().manage().window().setPosition(new Point(0,0)); //left side
		}else if(browser.equalsIgnoreCase("edge")) {
			DriverFactory.getdDriver().manage().window().setSize(new Dimension(800,600));
			DriverFactory.getdDriver().manage().window().setPosition(new Point(600,0)); // right side
		}
		DriverFactory.getdDriver().get("https://www.flipkart.com");
	}
	@After
	public void cleanup(Scenario  scenario) {
		if(DriverFactory.getdDriver() !=null) {
			new seleniumreusable(DriverFactory.getdDriver()).attachscreenshot(scenario);
			DriverFactory.quitDriver();
		}
	}
}
