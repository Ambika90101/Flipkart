package com.stefdefination;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;
import com.pages.Multiplesearch_page;

import io.cucumber.java.en.*;

public class Multiplesearch_stefdefination  {
	private Multiplesearch_page mp;

	@Given("Enter the {string} in the field")
	public void enter_the_in_the_field(String text) {
	   mp=new Multiplesearch_page(DriverFactory.getdDriver());
	   mp.Entersearch(text);
	}

	@When("click the search button")
	public void clcik_the_search_button() {
		mp.clicksearch();
	    	}

	@Then("It should navigates to the next page and display the corresponding page")
	public void it_should_navigates_to_the_next_page_and_display_the_corresponding_page() {
		seleniumreusable rs = new seleniumreusable(DriverFactory.getdDriver());
		rs.getTitle();
		System.out.println("************************************");
	rs.screenshot("C:\\Users\\sachi\\eclipse-workspace\\FlipkartEndtoend\\src\\test\\resources\\screenshots" + "\\search_"+System.currentTimeMillis()+".png");
	}



}
