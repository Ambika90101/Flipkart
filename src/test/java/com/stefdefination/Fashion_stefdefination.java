package com.stefdefination;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;
import com.pages.Fashion_page;

import io.cucumber.java.en.*;

public class Fashion_stefdefination {
	private seleniumreusable se;
	private Fashion_page fp;
	
	
	@Given("User to move Fashion link")
	public void user_to_move_fashion_link() {
		se=new seleniumreusable(DriverFactory.getdDriver());
		System.out.println("Before link Fashionlink");
		se.getTitle();
		fp=new Fashion_page(DriverFactory.getdDriver());
		fp.movefashionlink();
	    	}

	@When("Curser to move to the kids link")
	public void curser_to_move_to_the_kids_link() {
		fp.movekidslink();
	    	}

	@When("mover to girls dress and click")
	public void mover_to_girls_dress_and_click() {
		fp.clickgirlslink();
		
	    	}
	@When("click the price high to low link")
	public void click_the_price_high_to_low_link() {
		fp.clickprice();
	}

	@Then("It should display the relevent details and get the title")
	public void it_should_display_the_relevent_details_and_get_the_title() {
		System.out.println("After Clicking FashionLink");
		se.getTitle();
	    	}

}
