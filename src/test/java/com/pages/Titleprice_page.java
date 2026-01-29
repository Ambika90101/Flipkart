package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Baseclass.DriverFactory;
import com.Baseclass.Library;
import com.Reusabilityfunctions.seleniumreusable;

public class Titleprice_page {
	private WebDriver driver;

	private seleniumreusable se;
	public Titleprice_page(WebDriver driver) {
		this.driver=DriverFactory.getdDriver();
		PageFactory.initElements( driver,this);
	}
	@FindBy(xpath="//input[@name='q']")private WebElement Search;
	@FindBy(xpath="//button[@type='submit']")private WebElement searchicon;
	
	public void entersearch(String text) {
		se = new seleniumreusable(driver);
		se.enterValue(Search, text);
	}
public void clicksearchicon() {
	se.click(searchicon);
}
}
