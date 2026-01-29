package com.stefdefination;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;
import com.pages.Searchexcel_page;

import io.cucumber.java.en.*;

public class excelread_Stefdefination  {
	private Searchexcel_page sp;
	private seleniumreusable re ;
	@Given("Enter Search Text in the Search Field")
	public void enter_search_text_in_the_search_field() throws Throwable {
		sp = new Searchexcel_page(DriverFactory.getdDriver());
		sp.Searchwithexcel();
	}

	@When("click  Search Icon")
	public void click_search_icon() {
re = new seleniumreusable(DriverFactory.getdDriver());
re.screenshot("C:\\Users\\sachi\\eclipse-workspace\\FlipkartEndtoend\\target"+System.currentTimeMillis()+".png");
	}

	@Then("It Should Display the Relavent Result")
	public void it_should_display_the_relavent_result() {
	    re.getTitle();
	}


}
