package com.stefdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;
import com.pages.Filter_Page;

import io.cucumber.java.en.*;

public class Filter_stefdefination {
	private Filter_Page fp;
	private seleniumreusable se;
	
	@Then("Select Minimum and Maximum Amount")
	public void select_minimum_and_maximum_amount() throws Throwable {
		fp=new Filter_Page(DriverFactory.getdDriver());
		
		 String beforefilter = DriverFactory.getdDriver().findElement(By.xpath("(//div[@class='col col-7-12'])[1]")).getText();
				System.out.println("before Filter :" + beforefilter);
				fp.min();
				se=new seleniumreusable(DriverFactory.getdDriver());
				se.waits();
				fp.max();
				se.waits();
	    	}

	@Then("Select the Brand")
	public void select_the_brand() throws Throwable {
	   fp.brand();
	   se.waits();
	}

	@Then("Select the Ram")
	public void select_the_ram() throws Throwable {
		fp.ram();
		se.waits();
	}

	@Then("Select the Battery Capacity")
	public void select_the_battery_capacity() throws Throwable {
	    fp.clickbattery();
	    se.waits();
	}

	@Then("It should display the relavent result")
	public void it_should_display_the_relavent_result() {
		System.out.println("*********************************************");
		String afterfilter = DriverFactory.getdDriver().findElement(By.xpath("//div[text()='vivo Y81 (Black, 32 GB)']")).getText();
		System.out.println("after Filter :" + afterfilter);
	}

}
