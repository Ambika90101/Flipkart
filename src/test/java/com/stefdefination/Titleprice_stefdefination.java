package com.stefdefination;

import org.openqa.selenium.By;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;
import com.pages.Titleprice_page;

import io.cucumber.java.en.*;

public class Titleprice_stefdefination {
	private Titleprice_page tp;
	private seleniumreusable re;
	@Given("Enter the search text i the text field")
	public void enter_the_search_text_i_the_text_field() {
	 tp = new Titleprice_page(DriverFactory.getdDriver());
		tp.entersearch("shirts");
	    	}

	@When("click the search icon")
	public void click_the_search_icon() {
	    tp.clicksearchicon();
	}

	@Then("it should display the relevent details and get the title")
	public void it_should_display_the_relevent_details_and_get_the_title() {
	    re = new seleniumreusable(DriverFactory.getdDriver());
	    re.MultipleGettext(DriverFactory.getdDriver().findElements(By.xpath("//div[@class='p0C73x']")));
	}



}
