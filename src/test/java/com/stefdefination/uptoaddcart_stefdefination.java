package com.stefdefination;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;
import com.pages.uptoaddcart_page;

import io.cucumber.java.en.*;

public class uptoaddcart_stefdefination {
	private uptoaddcart_page up;
	 private seleniumreusable sr;
	@Given("User can move to the login link")
	public void user_can_move_to_the_login_link() throws Throwable {
		 up = new uptoaddcart_page(DriverFactory.getdDriver());
		  sr = new seleniumreusable(DriverFactory.getdDriver());
		  up.clickloginlink();
		  sr.waits();
		  up.moveloginlink();
		  sr.waits();
		  System.out.println("print parent window");
		  sr.getTitle();
		  	}

	@When("User can click the flipkart pluse zone")
	public void user_can_click_the_flipkart_pluse_zone() throws Throwable {
		up.moveflipkartplusezone();
		sr.waits();
		 	}

	@When("Mouse move to the Home&Furniture link")
	public void mouse_move_to_the_home_furniture_link() throws Throwable {
		up.movehomefurniture();
		sr.waits();
	    	}

	@When("Going to click the wall lamp")
	public void going_to_click_the_wall_lamp() throws Throwable {
		up.clickwalllamp();
		sr.waits();
	    }

	@When("Scroll down the page and click one perticular result")
	public void scroll_down_the_page_and_click_one_perticular_result() throws Throwable {
		up.clickoneresult();
		sr.waits();
	    }

	@When("Enter delivery code and click the check link")
	public void enter_delivery_code_and_click_the_check_link() throws Throwable {
		up.enterpincode();
		sr.waits();
	    	}

	@Then("Pincode should be checked and display and veriry the titles")
	public void pincode_should_be_checked_and_display_and_veriry_the_titles() {
		up.clickchecklink();
		System.out.println("print the child window");
		 sr = new seleniumreusable(DriverFactory.getdDriver());
		  sr.getTitle();
		  sr.screenshot("C:\\Users\\sachi\\eclipse-workspace\\FlipkartEndtoend\\src\\test\\resources\\screenshots\\uptoaddcart.png");
	    	}



}
